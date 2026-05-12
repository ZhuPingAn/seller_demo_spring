package com.seller.demo;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.seller.demo.mapper")
public class SellerDemoSpringApplication {
    public static void main(String[] args) {
        SpringApplication.run(SellerDemoSpringApplication.class, args);
    }
}