package com.scu.mssp.gateway;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan (basePackages = {"com.greenet.modun.common.dao"})
public class MsspGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsspGatewayApplication.class, args);
    }

}
