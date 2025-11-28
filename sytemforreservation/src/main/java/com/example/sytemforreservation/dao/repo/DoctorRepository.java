package com.example.sytemforreservation.dao.repo;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.dao.entity.PatientEntiti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<DoctorEntiti , Long>, JpaSpecificationExecutor<DoctorEntiti> {
    List<DoctorEntiti> findAllById(Long id);
}
