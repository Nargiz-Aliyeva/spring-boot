package com.myorders.dto;

import com.myorders.enums.OrderStatus;
import com.myorders.enums.PaymentStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ResponseDto {

    Long id;
    String customerName;
    LocalDateTime orderDate;
    Double price;
    OrderStatus orderStatus;
    PaymentStatus paymentStatus;
}
