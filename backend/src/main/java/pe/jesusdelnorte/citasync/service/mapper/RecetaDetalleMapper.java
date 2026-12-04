package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.RecetaDetalle;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.RecetaDetalleDTO;

/**
 * Mapper for the entity {@link RecetaDetalle} and its DTO {@link RecetaDetalleDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RecetaDetalleMapper extends EntityMapper<RecetaDetalleDTO, RecetaDetalle> {
    @Mapping(target = "atencion", source = "atencion", qualifiedByName = "atencionMedicaId")
    RecetaDetalleDTO toDto(RecetaDetalle s);

    @Named("atencionMedicaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AtencionMedicaDTO toDtoAtencionMedicaId(AtencionMedica atencionMedica);
}
