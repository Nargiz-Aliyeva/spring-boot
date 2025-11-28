package com.example.usermapper.service;

import com.example.usermapper.Mapper.UserMapper;
import com.example.usermapper.dao.entiti.UserEntiti;
import com.example.usermapper.dao.repo.UserRepo;
import com.example.usermapper.dto.UserRequestDto;
import com.example.usermapper.dto.UserResponseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepo userRepo;
    private final UserMapper userMapper;

    public Long addUser(UserRequestDto requestDto){
        return userRepo.save(userMapper.toEntity(requestDto)).getId();
    }
    public List<Long>addUserList(List<UserRequestDto>requestDtoList){
        var users =userRepo.saveAll(userMapper.toEntityList(requestDtoList));
        return users.stream().map(UserEntiti::getId).toList();
    }
public UserResponseDto getUserById(Long id){
        return userMapper.entitytoDto(userRepo.findById(id).orElseThrow(()->new RuntimeException("User not found by id :"+id)));

}
public List<UserResponseDto>getAllUsers(){
        return userMapper.entitytoDtoList(userRepo.findAll());

}
public  void deleteUser(Long id){
        userRepo.deleteById(id);

}
}
