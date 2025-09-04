package com.clientmanagement.motelservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;

@SpringBootApplication
@EnableEurekaClient
@EnableR2dbcAuditing
public class MotelServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MotelServiceApplication.class, args);
    }
}