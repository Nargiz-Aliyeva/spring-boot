package hcom.example.car_story.services;

import hcom.example.car_story.Mapper.MarkaMapper;
import hcom.example.car_story.dao.repository.MarkaRepository;
import hcom.example.car_story.dto.MarkaRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class MarkaServices {
    private  final MarkaRepository repository;
    private final MarkaMapper markaMapper;

    public  void  addMark (MarkaRequestDto dto){
//        repository.save(markaMapper.dtoToEntity(dto));
    }
}
