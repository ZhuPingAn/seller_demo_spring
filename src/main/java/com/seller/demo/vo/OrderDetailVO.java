package com.seller.demo.vo;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:42
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:42
 * @Description:
 */

import com.seller.demo.entity.OrderItem;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class OrderDetailVO {
    private String id;
    private BigDecimal totalPrice;
    private Integer status;
    private String statusText;
    private Date createTime;
    private Date payTime;
    private List<OrderItem> items;
}