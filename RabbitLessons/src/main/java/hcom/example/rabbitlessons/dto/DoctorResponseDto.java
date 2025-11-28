package hcom.example.rabbitlessons.dto;
import hcom.example.rabbitlessons.utill.enums.Specialty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class DoctorResponseDto {
    private String name;
    private Specialty specialty;
    private List<PatientResponseDto>patientEntities;
}
