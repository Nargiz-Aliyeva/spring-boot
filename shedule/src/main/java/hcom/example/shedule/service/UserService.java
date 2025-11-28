package hcom.example.shedule.service;

import hcom.example.shedule.dao.entity.UserEntity;
import hcom.example.shedule.dao.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    public List<UserEntity> getbDayList(){


        var entityList = userRepository.findAll();
return entityList.stream().filter((e)->e.getBDay().equals(LocalDate.now())).toList();
    }
}
