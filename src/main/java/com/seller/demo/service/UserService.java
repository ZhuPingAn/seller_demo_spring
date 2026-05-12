package com.seller.demo.service;

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.User;

public interface UserService {
    BaseResponse<User> login(String username, String password);
    BaseResponse<Void> register(User user);
    BaseResponse<User> getUserInfo(Integer id);
}
