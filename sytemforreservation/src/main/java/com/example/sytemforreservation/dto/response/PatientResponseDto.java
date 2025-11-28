package com.example.sytemforreservation.dto.response;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.dao.entity.PatientEntiti;
import com.example.sytemforreservation.utill.enums.BloodGroupEnums;
import com.example.sytemforreservation.utill.enums.DesiesEnums;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatientResponseDto {
    String patientName;
    String patientSurname;
    DesiesEnums desiesEnums;
    BloodGroupEnums bloodGroupEnums;
    Integer patientAge;
    List<DoctorResponseDto> doctorlar;

}
