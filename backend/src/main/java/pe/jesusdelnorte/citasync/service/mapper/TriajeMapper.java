package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.Triaje;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.TriajeDTO;

/**
 * Mapper for the entity {@link Triaje} and its DTO {@link TriajeDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TriajeMapper extends EntityMapper<TriajeDTO, Triaje> {
    @Mapping(target = "cita", source = "cita", qualifiedByName = "citaMedicaCodigoCita")
    TriajeDTO toDto(Triaje s);

    @Named("citaMedicaCodigoCita")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoCita", source = "codigoCita")
    CitaMedicaDTO toDtoCitaMedicaCodigoCita(CitaMedica citaMedica);
}
