package com.example.sytemforreservation.dao.repo;

import com.example.sytemforreservation.dao.entity.PatientEntiti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntiti , Long>, JpaSpecificationExecutor<PatientEntiti> {
List<PatientEntiti>findAllById(Long id);
}
