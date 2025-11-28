package hcom.example.gamerstudent.dto;

import hcom.example.gamerstudent.Enum.ErrorStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ErrorResponse {
    String message;
    ErrorStatus statusCode;
}
