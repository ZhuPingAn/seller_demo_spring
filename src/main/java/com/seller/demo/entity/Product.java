package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:14
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:14
 * @Description: 商品实体
 */

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
@TableName("product")
public class Product {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private BigDecimal price;
    private BigDecimal originalPrice;
    private String img;
    private String images;
    private String detail;
    private Integer categoryId;
    private Integer stock;
    private Integer sales;
    private Date createTime;
}
