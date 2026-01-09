package com.hexa.citasmedicas.Aplication.Ports.Out;

import java.util.List;

public interface ReportePort {
    byte[] generarReporteCitas(List<Long> idsCitas);
}
