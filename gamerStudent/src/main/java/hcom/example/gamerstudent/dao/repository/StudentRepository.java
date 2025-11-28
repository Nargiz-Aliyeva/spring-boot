package hcom.example.gamerstudent.dao.repository;

import hcom.example.gamerstudent.dao.entiti.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity , Long> {

}
