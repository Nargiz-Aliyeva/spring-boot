package hcom.example.rabbitlessons.service;

import hcom.example.rabbitlessons.dao.repository.PatientRepository;
import hcom.example.rabbitlessons.dto.PatientRequestDto;
import hcom.example.rabbitlessons.service.rabitEm.MessageProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;
    private final MessageProducer messageProducer;


    public void addPatient(PatientRequestDto dto) {

        messageProducer.sendMessage(dto);

    }
}
