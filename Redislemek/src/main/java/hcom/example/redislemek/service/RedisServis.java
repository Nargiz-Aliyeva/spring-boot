package hcom.example.redislemek.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisServis {

private final RedisTemplate<String , Object>redisTemplate;
public void setValue(String key,Object value){
 redisTemplate.opsForValue().set(key, value);
}
public Object getValue(String key){
    return redisTemplate.opsForValue().get(key);
}
    public void deleteValue(String key){redisTemplate.delete(key);

}
}
