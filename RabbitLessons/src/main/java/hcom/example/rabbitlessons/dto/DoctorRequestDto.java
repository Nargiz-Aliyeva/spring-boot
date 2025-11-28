package hcom.example.rabbitlessons.dto;

import hcom.example.rabbitlessons.utill.enums.Specialty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class DoctorRequestDto {
    private String name;
    private String surname;
    public Specialty specialty;

}
