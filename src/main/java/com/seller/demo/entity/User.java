package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 12:10
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 12:10
 * @Description: 用户实体
 */

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("user")
public class User {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String username;
    private String password;
    private String phone;
    private String avatar;
    private Date createTime;
    private Date updateTime;
}
