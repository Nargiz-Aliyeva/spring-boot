package hcom.example.rabbitlessons.mapper;

import hcom.example.rabbitlessons.dao.entity.DoctorEntiti;
import hcom.example.rabbitlessons.dao.entity.PatientEntity;
import hcom.example.rabbitlessons.dto.DoctorResponseDto;
import hcom.example.rabbitlessons.dto.PatientResponseDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DoctorMapper {
    DoctorResponseDto entityToDto(DoctorEntiti e);
    PatientResponseDto entityToDto(PatientEntity e);
    List<PatientResponseDto>entityToList(List<PatientEntity> e);
    List<DoctorResponseDto>entityToDtos(List<DoctorEntiti> entities);



}
