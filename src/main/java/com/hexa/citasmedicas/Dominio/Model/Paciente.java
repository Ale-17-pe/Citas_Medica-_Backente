package com.hexa.citasmedicas.Dominio.Model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Paciente {

    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String telefono;
    private String email;
    private String direccion;
    private Boolean activo;
    private Integer edad;
    private Usuario usuario;

}
