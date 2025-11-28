package com.example.sytemforreservation.dto.request;

import com.example.sytemforreservation.utill.enums.BloodGroupEnums;
import com.example.sytemforreservation.utill.enums.DesiesEnums;
import jakarta.persistence.Enumerated;
import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatientFilterRequestDto {
     String patientName;
     String surName;
     Integer age;
     Double balance;
    @Enumerated
     BloodGroupEnums bloodGroupEnums;
    @Enumerated
     DesiesEnums desiesEnums;
     Long doctorId;
    Integer page = 0;
    Integer size = 4;
}
