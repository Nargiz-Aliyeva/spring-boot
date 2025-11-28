package hcom.example.student.dao.repository;

import hcom.example.student.dao.entity.StudentEntiti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntiti , Long> {
}
