package com.example.vehicle.dao.repo;

import com.example.vehicle.dao.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface VehicleRepository extends JpaRepository<VehicleEntity , Long> , JpaSpecificationExecutor<VehicleEntity> {

}
