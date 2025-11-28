package com.example.vehiclecustomer.dao.repo;

import com.example.vehiclecustomer.dao.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CostomerRepo extends JpaRepository<CustomerEntity , Long> {
}
