package com.hexa.citasmedicas.Infraestructura.Repository.Model;

import lombok.AllArgsConstructor;
import lombok.Data;


import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private String role;
    private String nombre;
    private String email;
    private Long pacienteId;
}
