package com.correction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class CorrectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(CorrectionApplication.class, args);
    }
}
