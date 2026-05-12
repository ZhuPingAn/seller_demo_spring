package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:13
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:13
 * @Description: 分类实体
 */

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("category")
public class Category {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private String icon;
    private Integer sort;
}
