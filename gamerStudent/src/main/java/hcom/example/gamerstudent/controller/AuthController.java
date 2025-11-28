package hcom.example.gamerstudent.controller;

import hcom.example.gamerstudent.Service.AuthServices;
import hcom.example.gamerstudent.dto.AuthLoginRequestDto;
import hcom.example.gamerstudent.dto.AuthRequestDto;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("V2/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthServices authServices;
    @PostMapping("/register")
    public void authRegister(@Valid @RequestBody AuthRequestDto dto){
        authServices.register(dto);

    }
    @PostMapping("login")
    public void authLogin(@RequestBody AuthLoginRequestDto dto){
    authServices.login(dto);
    }
@GetMapping("/time/plus5min")
    public void getFiveMinutesLater(){
    System.out.println( LocalDateTime.now().plusMinutes(5));
}
//public void testTime(){
//        LocalDateTime now = LocalDateTime.now();
//    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//    vat
//}

}
