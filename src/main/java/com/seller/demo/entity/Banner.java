package com.seller.demo.entity;/*
 * @Author: Zhu PingAn
 * @Date: 2026/5/12 14:12
 * @LastEditors: Zhu PingAn
 * @LastEditTime: 2026/5/12 14:12
 * @Description: banner实体
 */

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("banner")
public class Banner {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String img;
    private String url;
    private Integer sort;
}
