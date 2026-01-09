package com.hexa.citasmedicas.Infraestructura.Repository.Model;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
