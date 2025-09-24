package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.repository.UserRepository;
import com.FreshCart.FreshCart.request.LoginRequest;
import com.FreshCart.FreshCart.request.RegisterRequest;
import com.FreshCart.FreshCart.response.LoginResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;

@Service
public class AuthServiceImp implements AuthService {
    private UserRepository userRepository ;
    private PasswordEncoder passwordEncoder;
    private JWTService jwtService ;
    private AuthenticationManager authenticationManager;

    public AuthServiceImp(UserRepository userRepository, JWTService jwtService, AuthenticationManager authenticationManager, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    @Override
    public void register(RegisterRequest input) throws Exception {
    if(!input.getPassword().equals(input.getConfirmPassword())){
        throw new Exception("Passwords don't match");

    }
        if(isEmailExist(input.getEmail())){
            throw new Exception("Email Already taken");

        }
        User user = createNewUser(input);
        userRepository.save(user);
    }
@Transactional(readOnly = true)
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate( new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
        User user = userRepository.findByEmail(loginRequest.getEmail()) .orElseThrow(() -> new IllegalArgumentException("invalid email or password"));
        String jwtToken = jwtService.generateToken(new HashMap<>(), user);
        return new LoginResponse(jwtToken);
    }

    private boolean isEmailExist(String email){
       return userRepository.findByEmail(email).isPresent();
    }

private User createNewUser(RegisterRequest input){
User user = new User();
user.setId(0);
user.setName(input.getName());
user.setEmail(input.getEmail());
user.setPhone(input.getPhone());
user.setPassword(passwordEncoder.encode(input.getPassword()));
    return user ;
    }






}
