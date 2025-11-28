package hcom.example.rabbitlessons.dao.repository;

import hcom.example.rabbitlessons.dao.entity.DoctorEntiti;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<DoctorEntiti , Long> {
}
