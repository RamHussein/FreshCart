package com.FreshCart.FreshCart.controller;

import com.FreshCart.FreshCart.entity.User;
import com.FreshCart.FreshCart.request.ForgetPasswordRequest;
import com.FreshCart.FreshCart.request.ResetPasswordRequest;
import com.FreshCart.FreshCart.request.UpateUserInfo;
import com.FreshCart.FreshCart.request.UpdatePasswordRequest;
import com.FreshCart.FreshCart.response.UpdateUserInfoResponse;
import com.FreshCart.FreshCart.services.UserService;
import jakarta.validation.Valid;
import org.hibernate.sql.Update;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PutMapping("/updatePassword")
    private void updatePassword(@Valid @RequestBody UpdatePasswordRequest updatePasswordRequest){
        userService.updatePassword(updatePasswordRequest);
    }
    @PutMapping("/updateInfo")
    private void updateInfo(@Valid @RequestBody UpateUserInfo upateUserInfo){
        userService.updateInfo(upateUserInfo);
    }
    @GetMapping("/getUserInfo")
    private UpdateUserInfoResponse updateInfo(){
       return userService.getUserInfo();
    }


}
