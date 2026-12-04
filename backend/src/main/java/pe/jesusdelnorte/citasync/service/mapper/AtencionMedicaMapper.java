package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;

/**
 * Mapper for the entity {@link AtencionMedica} and its DTO {@link AtencionMedicaDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AtencionMedicaMapper extends EntityMapper<AtencionMedicaDTO, AtencionMedica> {
    @Mapping(target = "cita", source = "cita", qualifiedByName = "citaMedicaCodigoCita")
    AtencionMedicaDTO toDto(AtencionMedica s);

    @Named("citaMedicaCodigoCita")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoCita", source = "codigoCita")
    CitaMedicaDTO toDtoCitaMedicaCodigoCita(CitaMedica citaMedica);
}
