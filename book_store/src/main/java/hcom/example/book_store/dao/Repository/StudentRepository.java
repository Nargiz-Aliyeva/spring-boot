package hcom.example.book_store.dao.Repository;

import hcom.example.book_store.dao.Entiti.StudentEntiti;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntiti ,Long> {
}
