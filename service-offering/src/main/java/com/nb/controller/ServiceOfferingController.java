package com.nb.controller;

import com.nb.modal.ServiceOffering;
import com.nb.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/service-offering")
@RequiredArgsConstructor
public class ServiceOfferingController {

    private final ServiceOfferingService serviceOfferingService;

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<Set<ServiceOffering>> getServiceOffringsBySalonId(
            @PathVariable("salonId") Long salonId,
            @RequestParam(required = false)Long categoryId){

        Set<ServiceOffering> serviceOfferings=serviceOfferingService.getAllServiceBySalonId(salonId,categoryId);
    return ResponseEntity.ok(serviceOfferings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceOffering> getServiceOffringsById(
            @PathVariable Long id) throws Exception {
        ServiceOffering serviceOffering=serviceOfferingService.getServiceBYId(id);
        return ResponseEntity.ok(serviceOffering);
    }

    @GetMapping("/list/{ids}")
    public ResponseEntity<Set<ServiceOffering>> getServicesByIds(
            @PathVariable Set<Long> ids
    ){
        Set<ServiceOffering> serviceOfferings=serviceOfferingService.getServicesByIds(ids);
        return ResponseEntity.ok(serviceOfferings);
    }
}
