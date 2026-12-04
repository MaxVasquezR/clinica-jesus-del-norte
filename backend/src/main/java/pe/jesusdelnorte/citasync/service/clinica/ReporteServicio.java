package pe.jesusdelnorte.citasync.service.clinica;

import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.ResumenCitasMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Reportes de gestión. La consulta agrupa en la base (JPQL con GROUP BY), no en memoria.
 */
@Service
@Transactional(readOnly = true)
public class ReporteServicio {

    private final MedicoRepository medicoRepository;

    public ReporteServicio(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public List<ResumenCitasMedicoDto> citasPorMedico(LocalDate desde, LocalDate hasta) {
        if (hasta.isBefore(desde)) {
            throw new ReglaNegocioException("La fecha final no puede ser anterior a la inicial.");
        }

        // El rango incluye el día final completo: [desde 00:00, hasta + 1 día 00:00) en hora de Lima.
        return medicoRepository
            .resumenCitasPorMedico(Horas.inicioDelDia(desde), Horas.inicioDelDia(hasta.plusDays(1)))
            .stream()
            .map(fila ->
                new ResumenCitasMedicoDto(
                    fila.getMedicoId(),
                    fila.getMedico(),
                    fila.getCodigoColegiatura(),
                    fila.getTotalCitas(),
                    fila.getFinalizadas(),
                    fila.getCanceladas(),
                    fila.getNoAsistio(),
                    fila.getRecaudado()
                )
            )
            .toList();
    }
}
