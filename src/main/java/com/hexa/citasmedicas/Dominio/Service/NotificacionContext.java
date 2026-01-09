package com.hexa.citasmedicas.Dominio.Service;

import com.hexa.citasmedicas.Aplication.Ports.Out.NotificacionPort;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service
public class NotificacionContext {

    private final NotificacionPort emailStrategy;
    private final NotificacionPort kafkaStrategy;
    private final NotificacionPort simuladaStrategy;

    // Inyecta las estrategias por nombre (según @Service("..."))
    public NotificacionContext(
            @Qualifier("email") NotificacionPort emailStrategy,
            @Qualifier("kafka") NotificacionPort kafkaStrategy,
            @Qualifier("simulada") NotificacionPort simuladaStrategy
    ) {
        this.emailStrategy = emailStrategy;
        this.kafkaStrategy = kafkaStrategy;
        this.simuladaStrategy = simuladaStrategy;
    }

    // 📧 Notifica por correo electrónico
    public void notificarCorreo(String destinatario, String asunto, String mensaje) {
        try {
            emailStrategy.enviarMensaje(destinatario, asunto, mensaje);
        } catch (Exception e) {
            log.error("Error enviando correo: {}", e.getMessage());
            simuladaStrategy.enviarMensaje(destinatario, asunto, mensaje);
        }
    }

    // 🚀 Notifica evento a través de Kafka
    public void notificarEvento(Object evento) {
        try {
            kafkaStrategy.enviarEvento(evento);
        } catch (Exception e) {
            log.error("Error enviando evento Kafka: {}", e.getMessage());
            simuladaStrategy.enviarEvento(evento);
        }
    }

    // 🧪 Fallback manual para pruebas
    public void notificarSimulada(String destinatario, String mensaje) {
        simuladaStrategy.enviarMensaje(destinatario, "Notificación simulada", mensaje);
    }
}