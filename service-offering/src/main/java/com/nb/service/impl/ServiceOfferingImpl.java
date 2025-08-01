package com.nb.service.impl;

import com.nb.modal.ServiceOffering;
import com.nb.payload.dto.CategoryDto;
import com.nb.payload.dto.SalonDto;
import com.nb.payload.dto.ServiceDto;
import com.nb.repository.ServiceOfferingRepository;
import com.nb.service.ServiceOfferingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ServiceOfferingImpl implements ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;

    @Override
    public ServiceOffering createService(SalonDto salonDto,
                                         ServiceDto serviceDto,
                                         CategoryDto categoryDto) {

        ServiceOffering serviceOffering=new ServiceOffering();
        serviceOffering.setImage(serviceDto.getImage());
        serviceOffering.setSalonId(salonDto.getId());
        serviceOffering.setDescription(serviceDto.getDescription());
        serviceOffering.setPrice(serviceDto.getPrice());
        serviceOffering.setAvailable(serviceDto.isAvailable());
        serviceOffering.setDuration(serviceDto.getDuration());
        serviceOffering.setName(serviceDto.getName());
        serviceOffering.setCategoryId(categoryDto.getId());

        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public ServiceOffering updateService(Long serviceId, ServiceOffering service) throws Exception {
        ServiceOffering serviceOffering=serviceOfferingRepository.findById(serviceId).orElseThrow(null);
        if(serviceOffering==null){
            throw new Exception("service not exist with id"+serviceId);
        }
        serviceOffering.setImage(service.getImage());
        serviceOffering.setDescription(service.getDescription());
        serviceOffering.setPrice(service.getPrice());
        serviceOffering.setAvailable(service.isAvailable());
        serviceOffering.setDuration(service.getDuration());
        serviceOffering.setName(service.getName());
        return serviceOfferingRepository.save(serviceOffering);
    }

    @Override
    public Set<ServiceOffering> getAllServiceBySalonId(Long salonId, Long categoryId) {
        Set<ServiceOffering> services = serviceOfferingRepository.findBySalonId(salonId);
        if(categoryId != null) {
            services=services.stream()
                    .filter(service -> service.getCategoryId() != null && service.getCategoryId().equals(categoryId))
                    .collect(Collectors.toSet());
        }

        return services;
    }

    @Override
    public Set<ServiceOffering> getServicesByIds(Set<Long> ids) {
        List<ServiceOffering> services=serviceOfferingRepository.findAllById(ids);
        return new HashSet<>(services);
    }

    @Override
    public ServiceOffering getServiceBYId(Long id) throws Exception {
        ServiceOffering serviceOffering=serviceOfferingRepository.findById(id).orElseThrow(null);

        if(serviceOffering==null){
            throw new Exception("service not exist with id"+id);
        }
        return serviceOffering;
    }
}
