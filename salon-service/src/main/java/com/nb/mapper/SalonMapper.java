package com.nb.mapper;

import com.nb.modal.Salon;
import com.nb.payload.dto.SalonDto;

public class SalonMapper {

    public static SalonDto mapToDto(Salon salon){
        if (salon == null) {
            return null;
        }

        SalonDto salonDTO = new SalonDto();
        salonDTO.setId(salon.getId());
        salonDTO.setName(salon.getName());
        salonDTO.setAddress(salon.getAddress());
        salonDTO.setPhoneNumber(salon.getPhoneNumber());
        salonDTO.setEmail(salon.getEmail());
        salonDTO.setCity(salon.getCity());
//        salonDTO.setIsOpen(salon.isOpen());
        salonDTO.setHomeService(salon.isHomeService());
        salonDTO.setActive(salon.isActive());
        salonDTO.setOwnerId(salon.getOwnerId());
        salonDTO.setOpenTime(salon.getOpenTime());
        salonDTO.setCloseTime(salon.getCloseTime());
        salonDTO.setImages(salon.getImages());
        salonDTO.setOwnerId(salon.getOwnerId());
        return salonDTO;
    }
}
