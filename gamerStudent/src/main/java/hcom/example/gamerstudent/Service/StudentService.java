package hcom.example.gamerstudent.Service;

import hcom.example.gamerstudent.dao.entiti.StudentEntity;
import hcom.example.gamerstudent.dao.repository.StudentRepository;
import hcom.example.gamerstudent.dto.StudentRequestDto;
import hcom.example.gamerstudent.dto.StudentResponseDto;
import hcom.example.gamerstudent.exception.AgeControllerException;
import lombok.RequiredArgsConstructor;
import hcom.example.gamerstudent.mapper.StudentMapper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final RedisService redisService;

    public void addStudent(StudentRequestDto dto) {

        if (dto.getAge()<18) throw new AgeControllerException("Yasiniz 18den boyuk olmalidir");

        var entity = StudentEntity.builder().name(dto.getName()).sunname(dto.getSurname()).age(dto.getAge()).cityCode(dto.getCityCode()).build();
        studentRepository.save(entity);
    }

    //public List<StudentResponseDto> getStudent(){
//        return studentMapper.entityToLiistDto(studentRepository.findAll());
//}
    @Cacheable("studentList")
    public List<StudentResponseDto> getStudent() {
        return studentMapper.entityToLiistDto(studentRepository.findAll());
    }
public Page<StudentEntity> getStudents(Integer page , Integer size){
        Pageable pageable = PageRequest .of(page,size);

        var entity = studentRepository.findAll(pageable);
        return entity;
}


public List<StudentEntity>getStudentList(){

        if (redisService.get("studentList")!=null){
return (List<StudentEntity>) redisService.get("studentList");
        }

    redisService.save("studentList",studentRepository.findAll());

        return studentRepository.findAll();
}

}
