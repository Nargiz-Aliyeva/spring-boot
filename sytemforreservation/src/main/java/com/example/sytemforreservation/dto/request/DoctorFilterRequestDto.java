package com.example.sytemforreservation.dto.request;

import com.example.sytemforreservation.utill.enums.DepartmentEnums;
import jakarta.persistence.Enumerated;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DoctorFilterRequestDto {
    String name;
    String surname;
    Integer age;
    DepartmentEnums departmentEnums;
Integer page = 0;
Integer size = 5;
}
