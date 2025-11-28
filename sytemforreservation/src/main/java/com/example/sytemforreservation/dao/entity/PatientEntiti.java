package com.example.sytemforreservation.dao.entity;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.utill.enums.BloodGroupEnums;
import com.example.sytemforreservation.utill.enums.DesiesEnums;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name="patient")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PatientEntiti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String patientName;
    @Column(name = "sur_name")
    String patientSurName;
    Integer age;
    Double balance;

    @Enumerated(EnumType.STRING)
    BloodGroupEnums bloodGroupEnums;

    @Enumerated(EnumType.STRING)
    DesiesEnums desiesEnums;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "doctor_id")
    DoctorEntiti doctorEntiti;
}
