package com.platform.order.web;

import com.platform.order.common.core.entity.Result;
import com.platform.order.common.redis.RedisProperties;
import com.platform.order.common.redis.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * com.platform.order.web
 * User: wangjun
 * Date: 2025/9/12 - 10:07
 * Description:
 */
@RestController
@RequestMapping(value = "redis")
public class RedisOrderController {

    @Autowired
    RedisService redisService;

    @Autowired
    private RedisProperties redisProperties; // ← 注入配置类，用于验证

    @GetMapping("/config")
    public String getRedisConfig() {
        return String.format(
                "Redis Host: %s, Port: %d, DB: %d",
                redisProperties.getHost(),
                redisProperties.getPort(),
                redisProperties.getDatabase()
        );
    }

    @GetMapping(value = "save")
    public Result<Object> save(Map<String,String> map) {
        redisService.set("aaaaaaaaaaaa","aaaaaaaaaaaa",1L, TimeUnit.HOURS);
        return Result.success();
    }
}
