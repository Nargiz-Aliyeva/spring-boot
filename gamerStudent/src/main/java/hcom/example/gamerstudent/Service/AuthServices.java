package hcom.example.gamerstudent.Service;

import hcom.example.gamerstudent.dao.entiti.AuthEntitiy;
import hcom.example.gamerstudent.dao.repository.AuthRepository;
import hcom.example.gamerstudent.dto.AuthLoginRequestDto;
import hcom.example.gamerstudent.dto.AuthRequestDto;
import hcom.example.gamerstudent.dto.IsValidPassword;
import hcom.example.gamerstudent.exception.InvalidPasswordExeption;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServices {
    private final AuthRepository authRepository;
//    public void register(AuthRequestDto dto){
//
//        if(!IsValidPassword.isValidPassword(dto.getPassword())){
//            throw new InvalidPasswordExeption("sifre uygun deyil");
//        }
//
//        authRepository.save(AuthEntitiy.builder().userName(dto.getUsername()).email(dto.getEmail()).password(dto.getPassword()).build());
//    }

    public void register(AuthRequestDto dto){
        String password  = dto.getPassword();
        if(!IsValidPassword.isValidPassword(password)){
            log.error("sifre sehvdir");
            throw new InvalidPasswordExeption("sifre yanlisdir");
        }
        log.info("....");
    }


    public String  login (AuthLoginRequestDto loginDto){
        Optional<AuthEntitiy> entity = authRepository.findByUserName(loginDto.getUserName());
        if (entity.isPresent()){
            AuthEntitiy entitiyData = entity.get();
        if (entitiyData.getPassword().equals(loginDto.getPassword())){
            return "Login ugurla tamamlandi";
        }
        else {
        return "parol sehvdir";
        }

        }else {
            return "Username ve ya sifre sehvdir";
        }
        }





}
