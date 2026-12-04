package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.HistorialCita;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.HistorialCitaDTO;

/**
 * Mapper for the entity {@link HistorialCita} and its DTO {@link HistorialCitaDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HistorialCitaMapper extends EntityMapper<HistorialCitaDTO, HistorialCita> {
    @Mapping(target = "cita", source = "cita", qualifiedByName = "citaMedicaCodigoCita")
    HistorialCitaDTO toDto(HistorialCita s);

    @Named("citaMedicaCodigoCita")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoCita", source = "codigoCita")
    CitaMedicaDTO toDtoCitaMedicaCodigoCita(CitaMedica citaMedica);
}
