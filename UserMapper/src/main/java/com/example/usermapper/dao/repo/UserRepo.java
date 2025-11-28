package com.example.usermapper.dao.repo;

import com.example.usermapper.dao.entiti.UserEntiti;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserEntiti , Long> {
}
