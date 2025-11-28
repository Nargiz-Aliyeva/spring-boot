package com.example.sytemforreservation.rest;

import com.example.sytemforreservation.dao.entity.PatientEntiti;
import com.example.sytemforreservation.dto.request.PatientFilterRequestDto;
import com.example.sytemforreservation.dto.request.PatientRequestDto;
import com.example.sytemforreservation.dto.response.PatientResponseDto;
import com.example.sytemforreservation.service.PatientService;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Table(name = "patient_table")
@RequestMapping("/api/v1/patient")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

@PostMapping
    public void addPatient( @RequestBody PatientRequestDto patientRequestDto){
    patientService.addPatient(patientRequestDto);
}
@GetMapping("/get")
    public List<PatientResponseDto> getPatient(){
    return patientService.getPatient();
}
@DeleteMapping("{id}")
    public void deletePatient(@PathVariable Long id){
    patientService.deletePatient(id);
}
@GetMapping
    public Page<PatientEntiti>getPatient(PatientFilterRequestDto patientFilterRequestDto){
    return patientService.getPatient(patientFilterRequestDto);
}



}
