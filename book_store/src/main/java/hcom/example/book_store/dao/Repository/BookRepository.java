package hcom.example.book_store.dao.Repository;

import hcom.example.book_store.dao.Entiti.BookEntiti;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<BookEntiti, Long> {
}
