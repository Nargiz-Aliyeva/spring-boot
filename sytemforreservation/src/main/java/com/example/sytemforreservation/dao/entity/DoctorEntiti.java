package com.example.sytemforreservation.dao.entity;


import com.example.sytemforreservation.utill.enums.DepartmentEnums;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Entity
@Table(name = "doctor_table")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class DoctorEntiti {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String name;
    String surname;
    Integer age;
    @Enumerated(EnumType.STRING)
     @Column(name = "departament_enums")
    DepartmentEnums departmentEnums;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    DoctorEntiti doctorEntiti;

}