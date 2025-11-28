package com.myorders.services;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisServices {
    private final RedisTemplate<String,Object> redisTemplate;
    public void setValue(String key ,Object value ){

    }
    public  Object getValue(String key){
        return redisTemplate.opsForValue().get(key);
    }


}
