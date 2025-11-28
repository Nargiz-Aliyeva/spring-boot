package com.example.usermapper.Controller;

import com.example.usermapper.dto.UserRequestDto;
import com.example.usermapper.dto.UserResponseDto;
import com.example.usermapper.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/user")
public class UserController {
private  final UserService userService;

@PostMapping("addUser")
public Long addUser (UserRequestDto requestDto){
    return userService.addUser(requestDto);
}
@PostMapping("addUsers")
    public List<Long>addUsers(List<UserRequestDto>requestDtoList){
    return userService.addUserList(requestDtoList);
}
@GetMapping("/id")
    public UserResponseDto getUserById(@PathVariable("id")Long id){
    return userService.getUserById(id);

}
@GetMapping("/get")
    public List<UserResponseDto> getSAllUsers(){
    return userService.getUserById()

//mapstract


}


}
