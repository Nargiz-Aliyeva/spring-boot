package com.example.sytemforreservation.spesification;


import com.example.sytemforreservation.dao.entity.PatientEntiti;
import com.example.sytemforreservation.dto.request.PatientFilterRequestDto;
import com.example.sytemforreservation.utill.enums.BloodGroupEnums;
import com.example.sytemforreservation.utill.enums.DesiesEnums;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.springframework.data.jpa.domain.Specification;

//String patientName;
//@Column(name = "sur_name  ")
//String patientSurName;
//Integer age;
//Double balance;

//@Enumerated(EnumType.STRING)
//BloodGroupEnums bloodGroupEnums;
//
//@Enumerated(EnumType.STRING)
//DesiesEnums desiesEnums;

public class PatientSpesification {
    public static Specification<PatientEntiti> hasPatientName(String name) {
        return ((root, query, criteriaBuilder) -> name == null ?
                criteriaBuilder.conjunction() :
                criteriaBuilder.like(criteriaBuilder.lower(root.get("patientName")), "%" + name.toLowerCase() + "%"));
    }

    public static Specification<PatientEntiti> hasPatientSurName(String surName) {
        return ((root, query, criteriaBuilder) -> surName == null ?
                criteriaBuilder.conjunction() :
                criteriaBuilder.like(criteriaBuilder.lower(root.get("patientSurName")), "%" + surName.toLowerCase() + "%"));
    }

    public static Specification<PatientEntiti> hasPatientAge(Integer age) {
        return (root, query, criteriaBuilder) -> age == null ? criteriaBuilder.conjunction() : criteriaBuilder.equal(root.get("age"), age);
    }


    public static Specification<PatientEntiti> filter(PatientFilterRequestDto dto) {
        return Specification.allOf(hasPatientName(dto.getPatientName()), hasPatientSurName(dto.getSurName()), hasPatientAge(dto.getAge()));
    }
}

