package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.AtencionDiagnostico;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.service.dto.AtencionDiagnosticoDTO;
import pe.jesusdelnorte.citasync.service.dto.AtencionMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;

/**
 * Mapper for the entity {@link AtencionDiagnostico} and its DTO {@link AtencionDiagnosticoDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AtencionDiagnosticoMapper extends EntityMapper<AtencionDiagnosticoDTO, AtencionDiagnostico> {
    @Mapping(target = "cie10", source = "cie10", qualifiedByName = "cie10Codigo")
    @Mapping(target = "atencion", source = "atencion", qualifiedByName = "atencionMedicaId")
    AtencionDiagnosticoDTO toDto(AtencionDiagnostico s);

    @Named("cie10Codigo")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigo", source = "codigo")
    Cie10DTO toDtoCie10Codigo(Cie10 cie10);

    @Named("atencionMedicaId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    AtencionMedicaDTO toDtoAtencionMedicaId(AtencionMedica atencionMedica);
}
