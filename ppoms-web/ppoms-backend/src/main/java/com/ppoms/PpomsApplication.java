package com.ppoms;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.ppoms.mapper")
public class PpomsApplication {
    public static void main(String[] args) {
        SpringApplication.run(PpomsApplication.class, args);
    }
}
