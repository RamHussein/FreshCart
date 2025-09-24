package com.FreshCart.FreshCart.services;

import com.FreshCart.FreshCart.request.ForgetPasswordRequest;
import com.FreshCart.FreshCart.request.ResetPasswordRequest;
import com.FreshCart.FreshCart.request.UpateUserInfo;
import com.FreshCart.FreshCart.request.UpdatePasswordRequest;
import com.FreshCart.FreshCart.response.UpdateUserInfoResponse;

public interface UserService {
void updatePassword(UpdatePasswordRequest updatepasswordrequest);
void updateInfo(UpateUserInfo updateUserinfo);
    UpdateUserInfoResponse getUserInfo();

    void sendPasswordResetToken(ForgetPasswordRequest forgetPasswordRequest);
    void resetPassword(ResetPasswordRequest resetPasswordRequest);
}
