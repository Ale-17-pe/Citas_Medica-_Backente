package com.hexa.citasmedicas.Infraestructura.Notificacion.Impl;

import com.hexa.citasmedicas.Aplication.Ports.Out.NotificacionPort;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Slf4j
@Service("email")
public class EmailNotificacionStrategy implements NotificacionPort {

    private final JavaMailSender mailSender;

    public EmailNotificacionStrategy(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void enviarMensaje(String destinatario, String asunto, String mensaje) {
        try {
            MimeMessage mime = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mime, true);
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(mensaje, true);
            mailSender.send(mime);

            log.info("📧 Correo enviado exitosamente a {}", destinatario);
        } catch (MessagingException e) {
            log.error("❌ Error enviando correo a {}: {}", destinatario, e.getMessage());
        }
    }

    @Override
    public void enviarEvento(Object evento) {
        log.info("📨 EmailNotificacionStrategy ignora envío de eventos (solo usa correo).");
    }
}