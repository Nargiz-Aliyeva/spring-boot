package com.example.vehicle.specification;

import com.example.vehicle.dao.entity.VehicleEntity;
import org.springframework.data.jpa.domain.Specification;

public class SpesificationServer {
    public static Specification<VehicleEntity> hasbrand(String brand){
        return ((r, q, cb) ->
                brand==null?cb.conjunction():cb.like(cb.lower(r.get("name"))
                ,"%"+brand.toLowerCase()+"%"));
    }

    public static Specification<VehicleEntity> hasModel(String model){
        return ((r, q, cb) ->
                model==null?cb.conjunction():cb.like(cb.lower(r.get("name"))
                        ,"%"+model.toLowerCase()+"%"));
    }
}

