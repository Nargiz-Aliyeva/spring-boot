package hcom.example.rabbitlessons.dao.entity;

import hcom.example.rabbitlessons.utill.enums.Specialty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "doctor")
@Builder
public class DoctorEntiti {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String surname;
    private Specialty specialty;
@ManyToMany
    @JoinTable(name = "patient_doctor", joinColumns = @JoinColumn(name = "doctor_id") , inverseJoinColumns =@JoinColumn (name = "patient_id"))
List<PatientEntity>patientEntities;

    public DoctorEntiti(String name, String surname, Specialty specialty) {
        this.name = name;
        this.surname = surname;
        this.specialty = specialty;
    }
}
