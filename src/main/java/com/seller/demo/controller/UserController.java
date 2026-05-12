package com.seller.demo.controller;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:03
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:03
 * @Description: 用户接口
 */

import com.seller.demo.entity.BaseResponse;
import com.seller.demo.entity.User;
import com.seller.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 登录
     * @param dto 用户实体，需要用到username和password
     * @return 返回用户信息
     */
    @PostMapping("/login")
    public BaseResponse<Map<String,Object>> userLogin(@RequestBody User dto) {

        BaseResponse<User> result = userService.login(dto.getUsername(), dto.getPassword());
        if(result.getCode() != 200){
            return BaseResponse.fail(result.getMsg());
        }
        User user = result.getData();
        Map<String,Object> map = new HashMap<>();
        map.put("id",user.getId());
        map.put("username",user.getUsername());
        map.put("phone",user.getPhone());
        map.put("avatar",user.getAvatar());
        map.put("token","token_"+user.getId());
        return BaseResponse.ok(map);
    }

    /**
     * 注册
     * @param user 用户实体，需要用到username，password，phone
     * @return 返回用户信息
     */
    @PostMapping("/register")
    public BaseResponse userRegister(@RequestBody User user) {
        return userService.register(user);
    }

    /**
     * 获取用户信息
     * @param userId 用户ID
     * @return 返回用户信息
     */
    @GetMapping("/info")
    public BaseResponse userInfo(@RequestParam("userId") Integer userId) {
        return userService.getUserInfo(userId);
    }
}
