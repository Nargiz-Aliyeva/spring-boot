package com.example.vehicle.controller;

import com.example.vehicle.dao.entity.VehicleEntity;
import com.example.vehicle.dto.PageResponseDto;
import com.example.vehicle.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/vehicle")
@RequiredArgsConstructor

public class VheicleController {
   private final VehicleService service;
   @GetMapping("get-page")
public PageResponseDto getPage(@RequestParam(value = "size",required = false,defaultValue = "1")Integer size,
                               @RequestParam(value = "page",required = false,defaultValue = "1")Integer page){
    return service.GetPageble(size, page);
    }



}
