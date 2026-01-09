package com.hexa.citasmedicas.Aplication.Ports.In;

import com.hexa.citasmedicas.Dominio.Model.Cita;

public interface RegistrarCitaUseCase {
    Cita registrar(Cita cita);
}
