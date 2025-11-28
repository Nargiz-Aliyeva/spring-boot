package hcom.example.car_story.services;

import hcom.example.car_story.client.CountClient;
import hcom.example.car_story.dto.CountResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Count6Service {
    private final CountClient countClient;
    public CountResponseDto getCount(){
        return countClient.countResponseDto();
    }

}
