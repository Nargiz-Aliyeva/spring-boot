package com.example.sytemforreservation.service;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.dao.repo.DoctorRepository;
import com.example.sytemforreservation.dto.request.DoctorFilterRequestDto;
import com.example.sytemforreservation.dto.request.DoctorRequestDto;
import com.example.sytemforreservation.dto.response.DoctorResponseDto;
import com.example.sytemforreservation.spesification.DoctorSpesification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DoctorService {
    private final DoctorRepository doctorRepository;



    public void addDoctor(DoctorRequestDto dto) {
        doctorRepository.save(DoctorEntiti.builder()
                .name(dto.getName())
                .surname(dto.getSurname())
                .age(dto.getAge())
                .departmentEnums(dto.getDepartmentEnums()).
                build());
    }
    public DoctorResponseDto updateDoctor(Long id , DoctorRequestDto doctorRequestDto){
        DoctorEntiti doctorEntiti =
                doctorRepository.findById(id).orElseThrow(()->new RuntimeException("Doctor id is not found"+id));
        doctorEntiti.setName(doctorRequestDto.getName());
        doctorEntiti.setSurname(doctorRequestDto.getSurname());
        doctorEntiti.setAge(doctorRequestDto.getAge());
        doctorEntiti.setDepartmentEnums(doctorRequestDto.getDepartmentEnums());
        doctorRepository.save(doctorEntiti);

        return updateDoctor(id , doctorRequestDto);
    }

public void deletedDoctor(Long id){
        DoctorEntiti doctorEntiti = doctorRepository.findById(id).orElseThrow(()->new RuntimeException("Doctor id is not found"+id));
        doctorRepository.delete(doctorEntiti);
}
public DoctorResponseDto getDoctorById(Long id){
    doctorRepository.findById(id);
    DoctorEntiti doctorEntiti = doctorRepository.findById(id).orElseThrow(()->new RuntimeException("Doctor not found with id"+id));
return DoctorResponseDto.builder()
        .doctorName(doctorEntiti.getName())
        .doctorSurname(doctorEntiti.getSurname())
        .doctorAge(doctorEntiti.getAge())
        .departmentEnums(doctorEntiti.getDepartmentEnums())
        .build();
}
public Page<DoctorEntiti>getDoctor(DoctorFilterRequestDto doctorFilterRequestDto){
    Pageable pageable = PageRequest.of(doctorFilterRequestDto.getPage() , doctorFilterRequestDto.getSize());
//    Specification <DoctorEntiti> spec = Specification.allOf(
//            DoctorSpesification.hasName(doctorFilterRequestDto.getName()),
//            DoctorSpesification.hassurName(doctorFilterRequestDto.getSurname()),
//            DoctorSpesification.hasAge(doctorFilterRequestDto.getAge())

 //   );
    Specification<DoctorEntiti> spec = DoctorSpesification.filter(doctorFilterRequestDto);
    Page<DoctorEntiti> doctorEntitis =doctorRepository.findAll(spec, pageable);
    return doctorEntitis;

}

}
// redis rabbit mq ,feinclient spring sec gateway jwt uniq test liqui pagination spesification , gateway auth olacaq
//turizim booking
// otel otaqlar funksiyalar
// breakfast falan
// customer otagi buron edir buron olunmus buron olaraq gorunur olunmamisdarda oluna biler kimi
//star sistemi musteri oteli rewiew etmeli comment ata bilmelidir
// rabbit ancaq notificationda olacaq
// commetler faq redisden gelecek
//gateway auth notification customer otelin ayri  , comment ulduz ayri mikroservise cixarila biler
//dekabirin 25 ne kimi