package hcom.example.gamerstudent.dto;


import java.util.regex.Pattern;

public class IsValidPassword {
    private static final String PASSWORD_PATTERN =
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#])[a-zA-Z0-9!@#]{8,16}$";
    public static boolean isValidPassword(String password) {
        if (password == null) return false;
        return Pattern.compile(PASSWORD_PATTERN).matcher(password).matches();
    }
}
