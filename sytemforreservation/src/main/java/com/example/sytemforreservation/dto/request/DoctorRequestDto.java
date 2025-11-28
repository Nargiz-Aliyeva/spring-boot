package com.example.sytemforreservation.dto.request;

import com.example.sytemforreservation.utill.enums.DepartmentEnums;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DoctorRequestDto {
String name;
String surname;
Integer age;
@Enumerated
DepartmentEnums departmentEnums;


}
