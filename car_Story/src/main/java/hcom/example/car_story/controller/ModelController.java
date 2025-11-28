package hcom.example.car_story.controller;

import hcom.example.car_story.dto.ModelRequestDto;
import hcom.example.car_story.services.ModelService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class ModelController {
    private  final ModelService modelservice;

    @PostMapping("/add")
    public void  addModel(@RequestBody ModelRequestDto dto){
        modelservice.addModel(dto);
    }
}
