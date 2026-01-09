package com.hexa.citasmedicas.Infraestructura.Notificacion.Impl;

import com.hexa.citasmedicas.Aplication.Ports.Out.NotificacionPort;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service("simulada")
public class SimuladaNotificacionStrategy implements NotificacionPort {

    @Override
    public void enviarMensaje(String destinatario, String asunto, String mensaje) {
        log.info("🧪 [Simulada] Notificación enviada a {}: {}", destinatario, mensaje);
    }

    @Override
    public void enviarEvento(Object evento) {
        log.info("🧪 [Simulada] Evento emitido: {}", evento);
    }
}
