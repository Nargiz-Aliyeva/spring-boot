package hcom.example.rabbitlessons.dao.entity;

import hcom.example.rabbitlessons.utill.enums.Disiase;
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
@Table(name ="patient")
@Builder
public class PatientEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String name;
    private Integer age;
    private  Double balance;
    private Disiase disiase;
@ManyToMany(mappedBy = "patientEntities")
    List<DoctorEntiti>entitis;

}
