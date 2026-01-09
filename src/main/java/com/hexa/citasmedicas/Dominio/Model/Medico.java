package com.hexa.citasmedicas.Dominio.Model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medico {
    private Long id;
    private String nombre;
    private String apellido;
    private String especialidad;
    private String telefono;
    private String email;
    private String cmp;
    private String horarioAtencion;
    private Long usuarioId;
    private Boolean activo;

}