package com.nb.service;

import com.nb.modal.Salon;
import com.nb.payload.dto.SalonDto;
import com.nb.payload.dto.UserDto;

import java.util.List;

public interface SalonService {
    Salon createSalon(SalonDto salonDto, UserDto user);

    Salon updateSalon(SalonDto salonDto, UserDto user,Long salonId) throws Exception;

    List<Salon> getAllSalons();

    Salon getSalonById(Long salonId) throws Exception;

    Salon getSalonByOwnerId(Long ownerId);

    List<Salon> searchSalonByCity(String city);
}
