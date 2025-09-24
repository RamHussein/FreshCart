package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.request.ForgetPasswordRequest;
import com.FreshCart.FreshCart.request.LoginRequest;
import com.FreshCart.FreshCart.request.RegisterRequest;
import com.FreshCart.FreshCart.request.ResetPasswordRequest;
import com.FreshCart.FreshCart.response.LoginResponse;
import com.FreshCart.FreshCart.services.AuthService;
import com.FreshCart.FreshCart.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    private final UserService userService;

    public AuthController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public void register(@Valid @RequestBody RegisterRequest registerRequest) throws Exception{
        authService.register(registerRequest);
    }
    @ResponseStatus(HttpStatus.ACCEPTED)
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest loginRequest) throws Exception{
       return authService.login(loginRequest);

    }
    @PostMapping("/forgetPassword")
    private String sendEmail(@RequestBody ForgetPasswordRequest forgetPasswordRequest){
        userService.sendPasswordResetToken(forgetPasswordRequest);
        return " a verification code is sent to your email" ;
    }

    @PostMapping("/resetPassword")
    private String resetPassword(@RequestBody ResetPasswordRequest resetPasswordRequest){
        userService.resetPassword(resetPasswordRequest);
        return "Password is reset succuessfully";
    }
}
