package pe.jesusdelnorte.citasync.service.clinica.dto;

import java.math.BigDecimal;

/**
 * Fila del reporte de citas e ingresos por médico (GET /api/reportes/citas-por-medico).
 */
public record ResumenCitasMedicoDto(
    Long medicoId,
    String medico,
    String codigoColegiatura,
    long totalCitas,
    long finalizadas,
    long canceladas,
    long noAsistio,
    BigDecimal recaudado
) {}
