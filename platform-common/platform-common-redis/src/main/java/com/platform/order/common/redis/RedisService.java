package com.platform.order.common.redis;

import com.platform.common.core.entity.Result;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * com.platform.common.redis
 * User: wangjun
 * Date: 2025/9/11 - 16:56
 * Description:
 */
@Service
@ConditionalOnClass(RedisTemplate.class)
public class RedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    public RedisService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Result<Object> getWithResult(String key) {
        try {
            Object val = redisTemplate.opsForValue().get(key);
            return Result.success(val);
        } catch (Exception e) {
            return Result.error("Redis 读取失败: " + e.getMessage());
        }
    }

    public void set(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    public Boolean delete(String key) {
        return redisTemplate.delete(key);
    }
}
