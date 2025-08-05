package com.pzhu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BossdemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(BossdemoApplication.class, args);
    }

}