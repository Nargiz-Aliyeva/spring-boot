package hcom.example.rabbitlessons.mapper;

import hcom.example.rabbitlessons.dao.entity.DoctorEntiti;
import hcom.example.rabbitlessons.dao.entity.PatientEntity;
import hcom.example.rabbitlessons.dto.DoctorResponseDto;
import hcom.example.rabbitlessons.dto.PatientResponseDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomMapper {

public PatientResponseDto entityToPatientDto(PatientEntity p ){
    return new PatientResponseDto(p.getName(), p.getAge(), p.getDisiase());
}
}
