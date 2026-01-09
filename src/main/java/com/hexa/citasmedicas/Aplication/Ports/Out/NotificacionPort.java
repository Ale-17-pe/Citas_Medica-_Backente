package com.hexa.citasmedicas.Aplication.Ports.Out;

import com.hexa.citasmedicas.Dominio.Model.Cita;

public interface NotificacionPort {
    void enviarMensaje(String destinatario, String asunto, String mensaje);
    void enviarEvento(Object evento);
}
