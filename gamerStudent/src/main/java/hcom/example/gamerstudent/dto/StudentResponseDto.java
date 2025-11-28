package hcom.example.gamerstudent.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentResponseDto {
    String name;
    String surname;
    Integer age;
    String cityCode;



}
