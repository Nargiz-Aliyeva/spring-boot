package hcom.example.gamerstudent.mapper;

import hcom.example.gamerstudent.dao.entiti.StudentEntity;
import hcom.example.gamerstudent.dto.StudentResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component

public class StudentMapper {
    public StudentResponseDto entityToDto(StudentEntity e){
        return  StudentResponseDto.builder().name(e.getName()).surname(e.getSunname()).age(e.getAge()).cityCode(e.getCityCode()).build();
    }
    public List<StudentResponseDto>entityToLiistDto(List<StudentEntity>entities){
        List<StudentResponseDto> dtos = new ArrayList<>();
        for(StudentEntity e:entities){
            dtos.add(entityToDto(e));
        }
        return dtos;

    }
}
