package hcom.example.rabbitlessons.dto;

import hcom.example.rabbitlessons.utill.enums.Disiase;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class PatientRequestDto {
    private String name;
    private Integer age;
    private  Double balance;
    private Disiase disiase;

}
