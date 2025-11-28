package hcom.example.car_story.Mapper;
import hcom.example.car_story.dao.entity.MarkaEntity;
import hcom.example.car_story.dao.entity.ModelEntity;
import hcom.example.car_story.dto.MarkaRequestDto;
import hcom.example.car_story.dto.MarkaResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MarkaMapper {
public MarkaEntity dtoToEntity (MarkaRequestDto dto){
    return  MarkaEntity .builder().name(dto.getName()).build();
}
//public MarkaResponseDto markaEntityToDto(MarkaEntity e){
//    return  MarkaResponseDto.builder() .name(e.getName()).carCount(e.getCarCount()).build();
//}
//public List<MarkaResponseDto> EntityToDto(MarkaEntity e , ModelEntity en){
//    List<MarkaResponseDto> dtos = new ArrayList<>();
//    dtos.add(markaEntityToDto(e,en));
//    return dtos;
//
//
//}
//public List<MarkaResponseDto>markEntitytoDto(List<MarkaEntity> entities){
//    return MarkaResponseDto.builder().build();
//}
}
