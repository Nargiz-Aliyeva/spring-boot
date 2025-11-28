package com.example.vehiclecustomer.service.impl;


import com.example.vehiclecustomer.dto.CustomerResponseDto;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

public interface CustomerService {
    void  addCustomer();
    List<CustomerResponseDto>getCustomer();

}

