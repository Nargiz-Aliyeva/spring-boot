package com.example.vehiclecustomer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CustomerRequestDto {
    String name;
    String surname;
    Double balance;

}
