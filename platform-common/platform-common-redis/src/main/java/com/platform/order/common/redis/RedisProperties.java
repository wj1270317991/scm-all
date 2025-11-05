package com.platform.order.common.redis;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * com.platform.common.redis
 * User: wangjun
 * Date: 2025/9/11 - 16:54
 * Description:
 */
@Data
@ConfigurationProperties(prefix = "common.redis")
public class RedisProperties {
    private String host = "localhost";
    private int port = 6379;
    private String password;
    private int database = 0;
    private int timeout = 5000;
}
