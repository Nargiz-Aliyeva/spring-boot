package hcom.example.car_story.controller;

import hcom.example.car_story.dto.CountResponseDto;
import hcom.example.car_story.services.Count6Service;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/jet-school")

public class CounController {
    private final Count6Service count6Service;
    @GetMapping("/get")
    public CountResponseDto getCount(){
        return count6Service.getCount();
    }


}
