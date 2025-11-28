package hcom.example.rabbitlessons.service;

import hcom.example.rabbitlessons.dao.entity.DoctorEntiti;
import hcom.example.rabbitlessons.dao.repository.DoctorRepository;
import hcom.example.rabbitlessons.dao.repository.PatientRepository;
import hcom.example.rabbitlessons.dto.DoctorRequestDto;
import hcom.example.rabbitlessons.dto.DoctorResponseDto;
import hcom.example.rabbitlessons.mapper.DoctorMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DoctorServices {
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final DoctorMapper doctorMapper;

public void addDoctor(DoctorRequestDto dto){

    var e = new DoctorEntiti(dto.getName(),dto.getSurname(),dto.getSpecialty());
    doctorRepository.save(e);

}
public  void  addPatient(Long patientId, Long doctorId){
    var patient = patientRepository.findById(patientId).orElseThrow(()->new RuntimeException("NOTpATIENT"));
    var doctor = doctorRepository.findById(doctorId).orElseThrow(()->new RuntimeException("not found "));
doctor.setPatientEntities(List.of(patient));





}

public List<DoctorResponseDto> getDoctors(){
    return doctorMapper.entityToDtos(doctorRepository.findAll());
}
}
