package hcom.example.rabbitlessons.dao.repository;

import hcom.example.rabbitlessons.dao.entity.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity , Long> {
}
