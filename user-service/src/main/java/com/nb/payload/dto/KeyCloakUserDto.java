package com.nb.payload.dto;

import lombok.Data;

@Data
public class KeyCloakUserDto {

    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String username;
}
