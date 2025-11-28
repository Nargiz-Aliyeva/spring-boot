package com.example.sytemforreservation.service;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.dao.entity.PatientEntiti;
import com.example.sytemforreservation.dao.repo.DoctorRepository;
import com.example.sytemforreservation.dao.repo.PatientRepository;
import com.example.sytemforreservation.dto.request.PatientFilterRequestDto;
import com.example.sytemforreservation.dto.request.PatientRequestDto;
import com.example.sytemforreservation.dto.response.DoctorResponseDto;
import com.example.sytemforreservation.dto.response.PatientResponseDto;
import com.example.sytemforreservation.spesification.DoctorSpesification;
import com.example.sytemforreservation.spesification.PatientSpesification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import static com.example.sytemforreservation.spesification.PatientSpesification.filter;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class  PatientService {
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public void addPatient(PatientRequestDto patientRequestDto){
        patientRepository.save(PatientEntiti.builder()
                .patientName(patientRequestDto.getPatientName())
                .patientSurName(patientRequestDto.getSurName())
                .age(patientRequestDto.getAge())
                .balance(patientRequestDto.getBalance())
                .bloodGroupEnums(patientRequestDto.getBloodGroupEnums())
                .desiesEnums(patientRequestDto.getDesiesEnums())
                .build());

    }
    public void updatePatient(Long id , PatientRequestDto patientRequestDto){
        PatientEntiti patientEntiti = patientRepository.findById(id).orElseThrow(()->new RuntimeException("Patient is not found with id"+id));
        DoctorEntiti doctorEntiti = doctorRepository.findById(patientRequestDto.getDoctorId()).orElseThrow(()->new  RuntimeException("Doctor is not found with id"+id));
        patientEntiti.setPatientName(patientRequestDto.getPatientName());
        patientEntiti.setPatientSurName(patientRequestDto.getSurName());
        patientEntiti.setAge(patientRequestDto.getAge());
        patientEntiti.setBalance(patientRequestDto.getBalance());
        patientEntiti.setBloodGroupEnums(patientRequestDto.getBloodGroupEnums());
        patientEntiti.setDesiesEnums(patientRequestDto.getDesiesEnums());
        patientRepository.save(patientEntiti);
 PatientRequestDto.builder()
        .patientName(patientEntiti.getPatientName())
        .surName(patientEntiti.getPatientSurName())
        .desiesEnums(patientEntiti.getDesiesEnums())
        .age(patientEntiti.getAge())
        .balance(patientEntiti.getBalance())
        .bloodGroupEnums(patientEntiti.getBloodGroupEnums())



        .build();
    }
    public PatientResponseDto deletePatient(Long id){
        PatientEntiti patientEntiti=patientRepository.findById(id).orElseThrow(()->new RuntimeException("Patient is not found with id"+id));
        patientRepository.delete(patientEntiti);
        return PatientResponseDto.builder()
                .patientName(patientEntiti.getPatientName())
                .patientSurname(patientEntiti.getPatientSurName())
                .patientAge(patientEntiti.getAge())
                .bloodGroupEnums(patientEntiti.getBloodGroupEnums())
                .build();

    }
    public List<PatientResponseDto> getPatient(){
        List<PatientEntiti> patientEntiti= patientRepository.findAll();
        List<DoctorEntiti> doctor = doctorRepository.findAllById(patientEntiti.getLast().getId());
        List<PatientResponseDto> dtos = new ArrayList<>();
        List<DoctorResponseDto> dtoDoctor = new ArrayList<>();


        for(PatientEntiti es : patientEntiti){
            DoctorResponseDto doctorDto = null;
            if (es.getDoctorEntiti() != null) {
                doctorDto = DoctorResponseDto.builder()
                        .doctorName(es.getDoctorEntiti().getName())
                        .doctorSurname(es.getDoctorEntiti().getSurname())
                        .doctorAge(es.getDoctorEntiti().getAge())
                        .build();
                dtoDoctor.add(doctorDto);
            }


            dtos.add(
                    PatientResponseDto.builder()
                            .patientName(es.getPatientName())
                            .patientSurname(es.getPatientSurName())
                            .patientAge(es.getAge())
                            .desiesEnums(es.getDesiesEnums())
                            .bloodGroupEnums(es.getBloodGroupEnums())
                            .doctorlar(dtoDoctor)
                            .build()
            );

        }

        return dtos;
    }
    public Page<PatientEntiti>getPatient(PatientFilterRequestDto patientFilterRequestDto) {
        Pageable pageable = PageRequest.of(patientFilterRequestDto.getPage(), patientFilterRequestDto.getSize());
//        Specification<PatientEntiti>specification=filter(patientFilterRequestDto);
//        return patientRepository.findAll(pageable,specification);
//

 Specification<PatientEntiti> specification = PatientSpesification.filter(patientFilterRequestDto);
        return patientRepository.findAll(specification , pageable);

 }
    }


//response id qoyuruq regueste

