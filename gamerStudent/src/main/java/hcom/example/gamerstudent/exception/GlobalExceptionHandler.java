package hcom.example.gamerstudent.exception;

import hcom.example.gamerstudent.Enum.ErrorStatus;
import hcom.example.gamerstudent.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        return ResponseEntity.badRequest().body(errors);


    }
    @ExceptionHandler(value = AgeControllerException.class)
    public ErrorResponse ageControlException(AgeControllerException ex ){
        return new ErrorResponse(ex.getMessage(), ErrorStatus.REJECT);
    }


@ExceptionHandler(value = InvalidPasswordExeption.class)
    public ResponseEntity<ErrorResponse> invalidPasswordControl(InvalidPasswordExeption ex){
        return ResponseEntity.badRequest().body(new ErrorResponse(ex.getMessage(),ErrorStatus.ERROR));
}

}
