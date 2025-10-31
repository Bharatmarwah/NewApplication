package in.bm.NewsApplication.SERVICE;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisService {

    @Autowired
    private RedisTemplate<String , Object> redisTemplate;

    public void set(String key, Object value,Long ttl) {
        if (key != null && value != null) {
            redisTemplate.opsForValue().set(key, value, ttl, TimeUnit.SECONDS);
        }else{
            throw new RuntimeException("Empty key and value");
        }
    }

    public <T> T get(String key){
        Object o = redisTemplate.opsForValue().get(key);

            return (T) o;

    }






}
