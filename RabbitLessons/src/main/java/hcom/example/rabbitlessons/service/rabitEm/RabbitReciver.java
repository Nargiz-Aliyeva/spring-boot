package hcom.example.rabbitlessons.service.rabitEm;

import hcom.example.rabbitlessons.dao.entity.PatientEntity;
import hcom.example.rabbitlessons.dao.repository.PatientRepository;
import hcom.example.rabbitlessons.dto.PatientRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class RabbitReciver {
    private final PatientRepository repository;
    @RabbitListener(queues = "User")
    public void addRabbit(PatientRequestDto dto){

    var entity = PatientEntity.builder().name(dto.getName()).age(dto.getAge()).balance(dto.getBalance()).disiase(dto.getDisiase()).build();
    repository.save(entity);
}
}
