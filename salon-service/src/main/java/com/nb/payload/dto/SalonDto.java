package com.nb.payload.dto;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import lombok.Data;

import java.time.LocalTime;
import java.util.List;

@Data
public class SalonDto {

    private Long id;

    private String name;

    private List<String> images;

    private String address;

    private String phoneNumber;

    private String email;

    private String city;

    private boolean isOpen;

    private boolean homeService;

    private boolean active;

    private Long ownerId;

    private LocalTime openTime;

    private LocalTime closeTime;
}
