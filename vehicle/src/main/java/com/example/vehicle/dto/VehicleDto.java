package com.example.vehicle.dto;

import com.example.vehicle.util.enums.Color;
import lombok.*;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class VehicleDto {
    String model;
    String brand;
    Color color;
}
