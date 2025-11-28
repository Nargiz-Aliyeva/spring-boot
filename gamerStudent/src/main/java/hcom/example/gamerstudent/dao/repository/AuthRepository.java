package hcom.example.gamerstudent.dao.repository;

import hcom.example.gamerstudent.dao.entiti.AuthEntitiy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<AuthEntitiy , Long> {
    Optional<AuthEntitiy> findByUserName(String userName);


}
