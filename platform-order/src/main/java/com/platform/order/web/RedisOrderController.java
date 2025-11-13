package com.platform.order.web;

import com.platform.common.core.entity.Result;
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



    @GetMapping(value = "save")
    public Result<Object> save(Map<String,String> map) {
        redisService.set("aaaaaaaaaaaa","aaaaaaaaaaaa",1L, TimeUnit.HOURS);
        return Result.success();
    }
}
