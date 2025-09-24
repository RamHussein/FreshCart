package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.PasswordResetToken;
import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.repository.TokenRepository;
import com.FreshCart.FreshCart.repository.UserRepository;
import com.FreshCart.FreshCart.request.ForgetPasswordRequest;
import com.FreshCart.FreshCart.request.ResetPasswordRequest;
import com.FreshCart.FreshCart.request.UpateUserInfo;
import com.FreshCart.FreshCart.request.UpdatePasswordRequest;
import com.FreshCart.FreshCart.response.UpdateUserInfoResponse;
import com.FreshCart.FreshCart.util.FindAutheticatedUser;
import jakarta.validation.constraints.Email;
import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Service
public class UserServiceImp implements UserService{
    private FindAutheticatedUser findAutheticatedUser;
            private UserRepository userRepository;
            private PasswordEncoder passwordEncoder;
            private TokenRepository tokenRepository;
            private EmailService emailService;

    public UserServiceImp(FindAutheticatedUser findAutheticatedUser, UserRepository userRepository, PasswordEncoder passwordEncoder, TokenRepository tokenRepository, EmailService emailService) {
        this.findAutheticatedUser = findAutheticatedUser;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
    }

    @Transactional
    @Override
    public void updatePassword(UpdatePasswordRequest updatepasswordrequest) {

        User currentUser = findAutheticatedUser.getAuthenticatedUser();
        if (!isOldPasswordmatches(currentUser.getPassword(), updatepasswordrequest.getOldPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Current password is not correct");
        }
        if (!isNewPasswordConfirmed(updatepasswordrequest.getNewPassword(), updatepasswordrequest.getNewPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, " passwords doesn't match");
        }
        if (!isNewPasswordDifferent(updatepasswordrequest.getOldPassword(), updatepasswordrequest.getNewPassword())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, " new password and old password are equals");
        }
        currentUser.setPassword(passwordEncoder.encode(updatepasswordrequest.getNewPassword()));
        userRepository.save(currentUser);


    }
@Transactional
    @Override
    public void updateInfo(UpateUserInfo updateUserinfo) {
        User user = findAutheticatedUser.getAuthenticatedUser();
        user.setEmail(updateUserinfo.getEmail());

        user.setName(updateUserinfo.getName());

        user.setPhone(updateUserinfo.getPhone());

    userRepository.save(user);



}

    @Transactional
    @Override
    public UpdateUserInfoResponse getUserInfo() {
        User user = findAutheticatedUser.getAuthenticatedUser();
        return new UpdateUserInfoResponse(
                user.getName(),
                user.getEmail(),
                user.getPhone()
        ) ;
    }
@Transactional
    @Override
    public void sendPasswordResetToken(ForgetPasswordRequest forgetPasswordRequest) {
   User user = userRepository.findByEmail(forgetPasswordRequest.getEmail()).orElseThrow(()-> new RuntimeException("No email found"));

   tokenRepository.deleteByUser(user);

   String token = String.valueOf(new Random().nextInt(900000) + 100000);
   PasswordResetToken resetToken = new PasswordResetToken();
   resetToken.setToken(token);
   resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(10));
   resetToken.setUser(user);
   emailService.sendEmail(forgetPasswordRequest.getEmail(), "Your password reset code email", "This is your reset code " + token);
   tokenRepository.save(resetToken);


    }
@Transactional
    @Override
    public void resetPassword(ResetPasswordRequest resetPasswordRequest) {
       if (!resetPasswordRequest.getNewPassword().equals(resetPasswordRequest.getConfirmPassword())){
           throw new RuntimeException("Passwords don't match");
       }

       PasswordResetToken resetToken = tokenRepository.findByToken(resetPasswordRequest.getToken()).orElseThrow(()-> new RuntimeException("Code is wrong"));
if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())){
    throw new RuntimeException("Your code is expired");

}

       User user = resetToken.getUser();
       user.setPassword(passwordEncoder.encode(resetPasswordRequest.getNewPassword()));
       userRepository.save(user);
    tokenRepository.delete(resetToken);



}


    private boolean isOldPasswordmatches(String currentPassword, String oldPassword){
return passwordEncoder.matches(oldPassword, currentPassword);
    }
    private boolean isNewPasswordConfirmed(String newPassword, String confrimedPasswords){
        return newPassword.equals(confrimedPasswords);
    }
    private boolean isNewPasswordDifferent(String oldPassword, String newPassword){
        return !oldPassword.equals(newPassword);
    }
}
