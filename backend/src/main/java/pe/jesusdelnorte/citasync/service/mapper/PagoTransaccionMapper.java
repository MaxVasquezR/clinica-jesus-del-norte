package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.PagoTransaccion;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.PagoTransaccionDTO;

/**
 * Mapper for the entity {@link PagoTransaccion} and its DTO {@link PagoTransaccionDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PagoTransaccionMapper extends EntityMapper<PagoTransaccionDTO, PagoTransaccion> {
    @Mapping(target = "cita", source = "cita", qualifiedByName = "citaMedicaCodigoCita")
    PagoTransaccionDTO toDto(PagoTransaccion s);

    @Named("citaMedicaCodigoCita")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoCita", source = "codigoCita")
    CitaMedicaDTO toDtoCitaMedicaCodigoCita(CitaMedica citaMedica);
}
