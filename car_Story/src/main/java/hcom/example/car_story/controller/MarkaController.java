package hcom.example.car_story.controller;

import hcom.example.car_story.dto.MarkaRequestDto;
import hcom.example.car_story.services.MarkaServices;
import jakarta.persistence.Id;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/marks")
@RequiredArgsConstructor

public class MarkaController {
    private  final MarkaServices markaServices;


    @PostMapping("/add")

    public void addMark(MarkaRequestDto markaRequestDto){

markaServices.addMark(markaRequestDto);
    }

}
