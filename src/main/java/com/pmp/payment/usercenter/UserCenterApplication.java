package com.pmp.payment.usercenter;

import com.pmp.payment.usercenter.mapper.UserInfoMapper;
import jakarta.annotation.Resource;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;




@SpringBootApplication
@MapperScan("com.pmp.payment.usercenter.mapper")
public class UserCenterApplication {



    public static void main(String[] args) {
        System.out.println("Hello World!");
        SpringApplication.run(UserCenterApplication.class, args);
    }


}



