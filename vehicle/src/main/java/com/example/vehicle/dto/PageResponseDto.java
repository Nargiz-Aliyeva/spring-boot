package com.example.vehicle.dto;

import com.example.vehicle.dao.entity.VehicleEntity;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PageResponseDto {
    Integer size;
    Integer page;
    Integer totalPage;
    List<VehicleEntity> content;

}
