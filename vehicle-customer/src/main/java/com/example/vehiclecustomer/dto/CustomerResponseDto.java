package com.example.vehiclecustomer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CustomerResponseDto {
    String name;
    String surname;
    Double balance;

}
