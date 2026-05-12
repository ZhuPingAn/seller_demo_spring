package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:42
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:42
 * @Description: 订单商品明细
 */

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;

@Data
@TableName("order_item")
public class OrderItem {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String orderId;
    private Integer productId;
    private String productName;
    private String productImg;
    private BigDecimal price;
    private Integer count;
}