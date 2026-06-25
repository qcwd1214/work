package com.ssm.work1;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
// 扫描mapper包，不加启动直接报错找不到UserMapper
@MapperScan("com.ssm.work1.mapper")
public class Work1Application {
    public static void main(String[] args) {
        SpringApplication.run(Work1Application.class, args);
    }
}
