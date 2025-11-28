package hcom.example.rabbitlessons.dto;

import hcom.example.rabbitlessons.utill.enums.Disiase;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PatientResponseDto {
    private String name;
    private  Integer age;
    private Disiase disiase;
}
