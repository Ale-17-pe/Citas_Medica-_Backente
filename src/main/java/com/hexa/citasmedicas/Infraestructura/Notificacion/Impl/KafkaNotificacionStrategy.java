package com.hexa.citasmedicas.Infraestructura.Notificacion.Impl;

import com.hexa.citasmedicas.Aplication.Ports.Out.NotificacionPort;
import com.hexa.citasmedicas.Dominio.Model.Cita;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service("kafka")
public class KafkaNotificacionStrategy implements NotificacionPort {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaNotificacionStrategy(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void enviarMensaje(String destinatario, String asunto, String mensaje) {
        log.info("📡 Notificación Kafka simulada (solo eventos reales usan enviarEvento).");

    }

    @Override
    public void enviarEvento(Object evento) {
        kafkaTemplate.send("citas-eventos", evento);
        log.info("🚀 Evento enviado a Kafka: {}", evento);
    }

}

