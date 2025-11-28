package hcom.example.gamerstudent.controller;

import hcom.example.gamerstudent.Service.StudentService;
import hcom.example.gamerstudent.dao.entiti.StudentEntity;
import hcom.example.gamerstudent.dto.StudentRequestDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/student")
public class StudentController {
private final StudentService service;

@PostMapping("/add")
    public void  studentCreate(@Valid @RequestBody StudentRequestDto dto){
    service.addStudent(dto);
}
@GetMapping("/get")
    public
Page<StudentEntity> getStudent(@RequestParam(value = "seyfe", required = false , defaultValue = "0p") Integer page,
                                          @RequestParam(value = "size" , defaultValue = "100000") Integer size) {
    return (Page<StudentEntity>) service.   getStudents(page, size);
}
@GetMapping("/data/get")
public List<StudentEntity>getStudentList(){
    return service.getStudentList();
}
}

