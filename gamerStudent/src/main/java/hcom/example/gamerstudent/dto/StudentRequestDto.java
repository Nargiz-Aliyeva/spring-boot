package hcom.example.gamerstudent.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.validation.annotation.Validated;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
@Validated
public class StudentRequestDto {
    @Size(min = 3,max = 16,message = "daxil etdiyiniz ad teleb edilen paraetre uy]un gelmelidir")
    String name;
    String surname;
   // @Pattern()
    Integer age;
    String cityCode;

}

