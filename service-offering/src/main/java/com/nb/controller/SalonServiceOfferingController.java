package com.nb.controller;

import com.nb.modal.ServiceOffering;
import com.nb.payload.dto.CategoryDto;
import com.nb.payload.dto.SalonDto;
import com.nb.payload.dto.ServiceDto;
import com.nb.service.ServiceOfferingService;
import com.nb.service.client.CategoryFeignClient;
import com.nb.service.client.SalonFeignClient;
import com.nb.service.client.UserFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/service-offering/salon-owner")
public class SalonServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;
    private final SalonFeignClient salonFeignClient;
    private final CategoryFeignClient categoryFeignClient;
    private final UserFeignClient userFeignClient;

    @PostMapping
    public ResponseEntity<ServiceOffering> createService(
            @RequestBody ServiceDto serviceDto,
            @RequestHeader("Authorization") String jwt) throws Exception {

        SalonDto salonDto=salonFeignClient.getSalonByOwnerId(jwt).getBody();


        CategoryDto categoryDto = categoryFeignClient
                .getCategoryBySalonAndId(
                        salonDto.getId(),          // salonId
                        serviceDto.getCategoryId() // categoryId
                )
                .getBody();
        if (categoryDto==null){
            throw new Exception("category is not present");
        }
     ServiceOffering serviceOfferings=serviceOfferingService.createService(salonDto,serviceDto,categoryDto);
        return ResponseEntity.ok(serviceOfferings);
    }

    @PutMapping("/id")
    public ResponseEntity<ServiceOffering> updateService(
            @PathVariable Long id,
            @RequestBody ServiceOffering serviceOffering) throws Exception {


        ServiceOffering serviceOfferings=serviceOfferingService.updateService(id, serviceOffering);
        return ResponseEntity.ok(serviceOfferings);
    }
}
