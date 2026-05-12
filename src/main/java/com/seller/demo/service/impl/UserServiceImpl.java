package com.seller.demo.service.impl;
/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:29
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:29
 * @Description: 用户接口实现
 */

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.User;
import com.seller.demo.mapper.UserMapper;
import com.seller.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public BaseResponse<User> login(String username, String password) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, username)
                .eq(User::getPassword, password);
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            return BaseResponse.fail("账号密码错误");
        }
        return BaseResponse.ok(user);
    }

    @Override
    public BaseResponse<Void> register(User user) {
        userMapper.insert(user);
        return BaseResponse.ok();
    }

    @Override
    public BaseResponse<User> getUserInfo(Integer id) {
        return BaseResponse.ok(userMapper.selectById(id));
    }
}
