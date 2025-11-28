package com.example.usermapper.Mapper;

import com.example.usermapper.dao.entiti.UserEntiti;
import com.example.usermapper.dto.UserRequestDto;
import com.example.usermapper.dto.UserResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserMapper {
public UserEntiti toEntity (UserRequestDto requestDto) {
    return UserEntiti.builder()
            .userName(requestDto.getUserName())
            .userSurname(requestDto.getUserSurname())
            .age(requestDto.getAge())
            .gender(requestDto.getGender())
            .build();
}
public List<UserEntiti>toEntityList(List<UserRequestDto >toDtoList){
    List<UserEntiti> users =new ArrayList<>();
    for (UserRequestDto requestDto: toDtoList){
        users.add(toEntity(requestDto));
    }

return users;

}
public UserResponseDto entitytoDto (UserEntiti responseDto){
    return UserResponseDto.builder()
            .userName(responseDto.getUserName())
            .userSurname(responseDto.getUserSurname())
            .age(responseDto.getAge())
            .gender(responseDto.getGender())
            .build();
}

public List<UserResponseDto> entitytoDtoList(List<UserEntiti> responseDtoList){
    List<UserResponseDto> response =new ArrayList<>();
    for (UserEntiti entiti:responseDtoList){
        response.add(entitytoDto(entiti));
    }
    return response;
}
}
