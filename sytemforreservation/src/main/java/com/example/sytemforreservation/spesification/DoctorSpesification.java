package com.example.sytemforreservation.spesification;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.dto.request.DoctorFilterRequestDto;
import com.example.sytemforreservation.utill.enums.DepartmentEnums;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import org.springframework.cloud.context.named.NamedContextFactory;
import org.springframework.data.jpa.domain.Specification;


public class DoctorSpesification
{
//    String name;
//    String surname;
//    Integer age;
//    @Enumerated(EnumType.STRING)
//    @Column(name = "departament_enums")
//    DepartmentEnums departmentEnums;

    public static Specification<DoctorEntiti> hasName(String name){
     return ((root, query, criteriaBuilder) -> name == null?
             criteriaBuilder.conjunction():
             criteriaBuilder.like(criteriaBuilder.lower(root.get("name")),"%"+name.toLowerCase()+"%"));
    }
    public static Specification<DoctorEntiti>hassurName(String surname){
        return ((root, query, criteriaBuilder) -> surname == null?
                criteriaBuilder.conjunction():
                criteriaBuilder.like(criteriaBuilder.lower(root.get("surname")
                ),"%"+surname.toLowerCase()+"%"));
    }
    //
    public static Specification<DoctorEntiti>hasAge(Integer age){
        return ((root, query, criteriaBuilder) -> age==null?
                criteriaBuilder.conjunction():
                criteriaBuilder.like(criteriaBuilder.lower(root.get("age")),"%"+age+"%"));
    }
    public  static Specification<DoctorEntiti> filter (DoctorFilterRequestDto doctorFilterRequestDto){
        return Specification.allOf(hasName(doctorFilterRequestDto.getName()),hassurName(doctorFilterRequestDto.getSurname()),hasAge(doctorFilterRequestDto.getAge()));
    }
}
