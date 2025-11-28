package hcom.example.student.services;

import jakarta.persistence.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StudentServices {
    @Cacheable("users")
    public String getUsers(){
        return null;

    }
    @CacheEvict(value = "users" , allEntries = true)
    public void deletedCache(){

    }

}
