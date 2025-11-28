package hcom.example.gamerstudent.exception;

public class InvalidPasswordExeption extends RuntimeException {
    public InvalidPasswordExeption(String message) {
        super(message);
    }
}
