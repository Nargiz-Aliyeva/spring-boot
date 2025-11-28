package com.example.vehicle.service;

import com.example.vehicle.dao.entity.VehicleEntity;
import com.example.vehicle.dao.repo.VehicleRepository;
import com.example.vehicle.dto.PageResponseDto;
import com.example.vehicle.specification.SpesificationServer;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {
    private final VehicleRepository vehicleRepository;
    public List<VehicleEntity>getSpec(String brands,String model){
        Specification<VehicleEntity>spec=Specification.allOf(SpesificationServer.hasbrand(brands),SpesificationServer.hasModel(model));
        return vehicleRepository.findAll(spec);
    }
    public PageResponseDto GetPageble(Integer size , Integer page){
        Page<VehicleEntity> pageable = vehicleRepository.findAll(PageRequest.of(size,page));
        return new PageResponseDto(pageable.getSize(),pageable.getNumber(),pageable.getTotalPages(),pageable.getContent()   );
    }
}
