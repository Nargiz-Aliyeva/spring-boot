package hcom.example.car_story.services;

import hcom.example.car_story.dao.entity.MarkaEntity;
import hcom.example.car_story.dao.entity.ModelEntity;
import hcom.example.car_story.dao.repository.MarkaRepository;
import hcom.example.car_story.dao.repository.ModelRepository;
import hcom.example.car_story.dto.MarkaResponseDto;
import hcom.example.car_story.dto.ModelRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelService {
private  final ModelRepository repository;
private final MarkaRepository markaRepository;
public void addModel(ModelRequestDto dto) {
    MarkaEntity marka = markaRepository.findById(dto.getMarkaId()).orElseThrow(() -> new RuntimeException("marka not found"));
var model = ModelEntity.builder().modelName(dto.getModelName()).price(dto.getPrice()).marka(marka).build();
repository.save(model);
marka.setCarCount(marka.getCarCount()+1);
markaRepository.save(marka);
}

}
