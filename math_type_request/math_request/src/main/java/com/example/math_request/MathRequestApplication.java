package com.example.math_request;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"controller" , "service"})

public class MathRequestApplication {

    public static void main(String[] args) {
        SpringApplication.run(MathRequestApplication.class, args);
    }

}
