package com.example.sytemforreservation.dto.response;

import com.example.sytemforreservation.utill.enums.BloodGroupEnums;
import com.example.sytemforreservation.utill.enums.DepartmentEnums;
import com.example.sytemforreservation.utill.enums.DesiesEnums;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DoctorResponseDto {
    String doctorName;
    String doctorSurname;
    Integer doctorAge;
    DepartmentEnums departmentEnums;

}
