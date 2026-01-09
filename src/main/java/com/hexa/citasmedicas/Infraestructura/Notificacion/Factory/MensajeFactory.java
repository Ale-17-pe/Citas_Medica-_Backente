package com.hexa.citasmedicas.Infraestructura.Notificacion.Factory;

import org.springframework.stereotype.Component;

@Component
public class MensajeFactory {
    public String generarMensajeCita(String nombrePaciente, String nombreMedico, String fecha) {
        return String.format("""
                <html>
                <body>
                    <h2>📅 Cita médica confirmada</h2>
                    <p>Estimado/a <b>%s</b>,</p>
                    <p>Su cita con el Dr. <b>%s</b> ha sido programada para el día <b>%s</b>.</p>
                    <p>Gracias por confiar en nuestro servicio.</p>
                </body>
                </html>
                """, nombrePaciente, nombreMedico, fecha);
    }

    public String generarMensajeCancelacion(String nombrePaciente, String fecha) {
        return String.format("""
                <html>
                <body>
                    <h2>❌ Cita cancelada</h2>
                    <p>Estimado/a <b>%s</b>, su cita programada para el <b>%s</b> ha sido cancelada.</p>
                </body>
                </html>
                """, nombrePaciente, fecha);
    }

    public String generarMensajeRecordatorio(String nombrePaciente, String fecha) {
        return String.format("""
                <html>
                <body>
                    <h2>⏰ Recordatorio de cita</h2>
                    <p>Estimado/a <b>%s</b>, le recordamos su cita médica para el día <b>%s</b>.</p>
                </body>
                </html>
                """, nombrePaciente, fecha);
    }
}
