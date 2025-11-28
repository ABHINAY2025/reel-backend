package com.reelongo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.reelongo")
public class ReelOnGoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReelOnGoApplication.class, args);
    }
}
