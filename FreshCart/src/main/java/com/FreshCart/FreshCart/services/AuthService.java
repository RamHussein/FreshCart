package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.request.LoginRequest;
import com.FreshCart.FreshCart.request.RegisterRequest;
import com.FreshCart.FreshCart.response.LoginResponse;

public interface AuthService {
    void register(RegisterRequest input) throws  Exception ;
    LoginResponse login(LoginRequest loginRequest);
}
