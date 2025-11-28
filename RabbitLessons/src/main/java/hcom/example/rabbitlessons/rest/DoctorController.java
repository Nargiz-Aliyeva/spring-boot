package hcom.example.rabbitlessons.rest;

import hcom.example.rabbitlessons.dto.DoctorResponseDto;
import hcom.example.rabbitlessons.service.DoctorServices;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/many")
public class DoctorController {
    private final DoctorServices doctorServices;
    @GetMapping("/get")
    public List<DoctorResponseDto>getDoctors(){
        return doctorServices.getDoctors();
    }

}
