package com.example.usermapper.dto;

import com.example.usermapper.utill.Gender;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserRequestDto {
    String userName;
    String userSurname;
    Integer age;
    Gender gender;

}
