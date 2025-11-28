package com.myorders.dto;

import com.myorders.enums.OrderStatus;
import com.myorders.enums.PaymentStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class RequestDto {
    String customerName;
    LocalDateTime orderDate;
    Double price;
    OrderStatus orderStatus;
    PaymentStatus paymentStatus;
}
