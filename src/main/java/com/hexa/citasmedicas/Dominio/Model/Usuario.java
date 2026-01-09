package com.hexa.citasmedicas.Dominio.Model;

import com.hexa.citasmedicas.Dominio.Enum.Role;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Usuario {
    private Long id;
    private String nombre;
    private String dni;
    private String email;
    private String password;
    private Role role;
    private Paciente paciente;
    @Builder.Default
    private boolean activo = true;
}