package com.example.sytemforreservation.dto.request;

import com.example.sytemforreservation.utill.enums.BloodGroupEnums;
import com.example.sytemforreservation.utill.enums.DesiesEnums;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.properties.bind.DefaultValue;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatientRequestDto {
    private String patientName;
    private String surName;
    private Integer age;
    private Double balance;
    @Enumerated
    private BloodGroupEnums bloodGroupEnums;
    @Enumerated
    private DesiesEnums desiesEnums;
    private Long doctorId;
}
