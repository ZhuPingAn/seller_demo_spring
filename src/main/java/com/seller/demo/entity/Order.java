package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:09
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:09
 * @Description: 订单实体
 */

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;


@Data
@TableName("order")
public class Order {
    @TableId
    private String id;
    private Integer userId;
    private BigDecimal totalPrice;
    private Integer status;
    private Date createTime;
    private Date payTime;
}