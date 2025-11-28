package hcom.example.redislemek.dao.repository;

import hcom.example.redislemek.dao.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<BookEntity ,Long> {
}
