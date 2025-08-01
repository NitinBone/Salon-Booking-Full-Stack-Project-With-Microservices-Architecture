package com.nb.service;

import com.nb.modal.ServiceOffering;
import com.nb.payload.dto.CategoryDto;
import com.nb.payload.dto.SalonDto;
import com.nb.payload.dto.ServiceDto;

import java.util.Set;

public interface ServiceOfferingService {

    ServiceOffering createService(SalonDto salonDto,
                                  ServiceDto serviceDto,
                                  CategoryDto categoryDto);

    ServiceOffering updateService(Long serviceId,ServiceOffering serviceOffering) throws Exception;

    Set<ServiceOffering> getAllServiceBySalonId(Long salonId,Long categoryId);

    Set<ServiceOffering> getServicesByIds(Set<Long> ids);

    ServiceOffering getServiceBYId(Long id) throws Exception;
}
