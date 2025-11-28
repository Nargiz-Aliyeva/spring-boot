package hcom.example.car_story.client;

import hcom.example.car_story.dto.CountResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "Olsun.in",url="https://olsun.in/api.jet/student")
public interface CountClient {
    @GetMapping("/get")
    CountResponseDto countResponseDto();
}
