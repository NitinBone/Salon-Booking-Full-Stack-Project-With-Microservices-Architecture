package com.nb.controller;

import com.nb.mapper.SalonMapper;
import com.nb.modal.Salon;
import com.nb.payload.dto.SalonDto;
import com.nb.payload.dto.UserDto;
import com.nb.service.SalonService;
import com.nb.service.client.UserFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/api/salons")
@RequiredArgsConstructor
public class SalonController {

    private final SalonService salonService;

    private final UserFeignClient userFeignClient;

    // http://localhost:5002/api/salons
    @PostMapping
    public ResponseEntity<SalonDto> createSalon(@RequestBody SalonDto salonDto,
                                                @RequestHeader("Authorization") String jwt) throws Exception {

        UserDto userDto=userFeignClient.getUserProfile(jwt).getBody();

        Salon salon=salonService.createSalon(salonDto,userDto);
        SalonDto salonDto1= SalonMapper.mapToDto(salon);
        return ResponseEntity.ok(salonDto1);
    }

    // http://localhost:5002/api/salon/2
    @PatchMapping("/{id}")
    public ResponseEntity<SalonDto> UpdateSalon(
            @PathVariable("id") Long SalonId,
            @RequestBody SalonDto salonDto,
            @RequestHeader("Authorization") String jwt) throws Exception
             {
        UserDto userDto=userFeignClient.getUserProfile(jwt).getBody();

        Salon salon=salonService.updateSalon(salonDto,userDto,SalonId);
        SalonDto salonDto1= SalonMapper.mapToDto(salon);
        return ResponseEntity.ok(salonDto1);
    }

    // http://localhost:5002/api/salon
    @GetMapping
    public ResponseEntity<List<SalonDto>> getSalons() {
        List<Salon> salons = salonService.getAllSalons();
        List<SalonDto> salonDtos = salons.stream()
                .map(SalonMapper::mapToDto)
                .toList();
        return ResponseEntity.ok(salonDtos);
    }

    // http://localhost:5002/api/salons/3
    @GetMapping("/{id}")
    public ResponseEntity<SalonDto> getSalonById(@PathVariable("id") Long salonId) throws Exception {
        Salon salon=salonService.getSalonById(salonId);
        SalonDto salonDto=SalonMapper.mapToDto(salon);
        return ResponseEntity.ok(salonDto);
    }

    // http://localhost:5002/api/salon/{search}
    @GetMapping("/search")
    public ResponseEntity<List<SalonDto>> searchSalons(@RequestParam("city") String city){
        List<Salon> salons=salonService.searchSalonByCity(city);
        List<SalonDto> salonDtos=salons.stream()
                .map(SalonMapper::mapToDto)
                .toList();
        return ResponseEntity.ok(salonDtos);
    }

    // http://localhost:5002/api/owner/{id}
    @GetMapping("/owner")
    public ResponseEntity<SalonDto> getSalonByOwnerId(
            @RequestHeader("Authorization") String jwt
    ) throws Exception {

        UserDto userDto=userFeignClient.getUserProfile(jwt).getBody();

        if(userDto==null){
            throw new Exception("user not found from jwt...");
        }

        Salon salon=salonService.getSalonByOwnerId(userDto.getId());
        SalonDto salonDto=SalonMapper.mapToDto(salon);
        return ResponseEntity.ok(salonDto);
    }

}
