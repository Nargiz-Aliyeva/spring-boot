package hcom.example.rabbitlessons.rest;

import hcom.example.rabbitlessons.dto.PatientRequestDto;
import hcom.example.rabbitlessons.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/api")
public class PatientController {
    private final PatientService patientService;
    @PostMapping("/add")
    public void addPatient(@RequestBody PatientRequestDto dto){
        patientService.addPatient(dto);
    }
}
