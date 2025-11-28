package hcom.example.gamerstudent.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/vi/cache")
public class CashController {
    @CacheEvict(value = "studentList", allEntries = true)
    @DeleteMapping("/delete-cache")
    public String cacheDelete(){
        return "cache temizlendi.";
    }
}
