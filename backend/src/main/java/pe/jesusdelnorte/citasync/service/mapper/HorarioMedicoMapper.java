package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.HorarioMedico;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.service.dto.HorarioMedicoDTO;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;

/**
 * Mapper for the entity {@link HorarioMedico} and its DTO {@link HorarioMedicoDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface HorarioMedicoMapper extends EntityMapper<HorarioMedicoDTO, HorarioMedico> {
    @Mapping(target = "medico", source = "medico", qualifiedByName = "medicoCodigoColegiatura")
    HorarioMedicoDTO toDto(HorarioMedico s);

    @Named("medicoCodigoColegiatura")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoColegiatura", source = "codigoColegiatura")
    MedicoDTO toDtoMedicoCodigoColegiatura(Medico medico);
}
