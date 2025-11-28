package hcom.example.shedule.dao.repository;

import hcom.example.shedule.dao.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<UserEntity , Long> {
}
