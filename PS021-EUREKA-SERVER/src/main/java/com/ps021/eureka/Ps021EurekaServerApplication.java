package com.ps021.eureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class Ps021EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(Ps021EurekaServerApplication.class, args);
    }
}
