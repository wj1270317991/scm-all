package com.platform.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


/**
 * PACKAGE_NAME om.platform
 * User: wangjun
 * Date: 2025/9/11 - 17:51
 * Description:
 */

@SpringBootApplication(scanBasePackages = {"com.platform"})
public class OrderServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }
}
