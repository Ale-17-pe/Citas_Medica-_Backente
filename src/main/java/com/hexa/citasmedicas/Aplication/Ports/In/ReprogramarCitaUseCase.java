package com.hexa.citasmedicas.Aplication.Ports.In;

import java.time.LocalDateTime;

public interface ReprogramarCitaUseCase {
    void reprogramar(Long idCita, LocalDateTime nuevaFecha);
}
