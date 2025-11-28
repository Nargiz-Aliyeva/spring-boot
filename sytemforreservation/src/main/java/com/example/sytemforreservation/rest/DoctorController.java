package com.example.sytemforreservation.rest;

import com.example.sytemforreservation.dao.entity.DoctorEntiti;
import com.example.sytemforreservation.dto.request.DoctorFilterRequestDto;
import com.example.sytemforreservation.dto.request.DoctorRequestDto;
import com.example.sytemforreservation.dto.response.DoctorResponseDto;
import com.example.sytemforreservation.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {
    private final DoctorService doctorService;
    @PostMapping
public void addDoctor (@RequestBody DoctorRequestDto doctorRequestDto){
         doctorService.addDoctor(doctorRequestDto);

    }
    @PutMapping("/{id}")
    public ResponseEntity<DoctorResponseDto> updateDoctor(
            @PathVariable Long id,
            @RequestBody DoctorRequestDto doctorRequestDto){
      DoctorResponseDto doctorResponseDto =  doctorService.updateDoctor(id, doctorRequestDto);
        return  updateDoctor(id , doctorRequestDto);

    }
@DeleteMapping("/{id}")
public  void deleteDoctor(@PathVariable Long id ){
        doctorService.deletedDoctor(id);

}
@GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDto>getDoctorById(@PathVariable Long id){
        return  ResponseEntity.ok(doctorService.getDoctorById(id));
}



@GetMapping
public Page<DoctorEntiti>getDoctor(DoctorFilterRequestDto filterRequestDto){
        return doctorService.getDoctor(filterRequestDto);
}






































}
