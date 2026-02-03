package com.shang.fish_plus;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.shang.fish_plus.mapper") // 扫描Mapper接口
public class FishPlusApplication {

    public static void main(String[] args) {
        SpringApplication.run(FishPlusApplication.class, args);
    }

}
