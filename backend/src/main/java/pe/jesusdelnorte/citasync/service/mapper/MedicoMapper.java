package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;
import pe.jesusdelnorte.citasync.service.dto.PersonaDTO;

/**
 * Mapper for the entity {@link Medico} and its DTO {@link MedicoDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MedicoMapper extends EntityMapper<MedicoDTO, Medico> {
    @Mapping(target = "persona", source = "persona", qualifiedByName = "personaNumeroDocumento")
    MedicoDTO toDto(Medico s);

    @Named("personaNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    PersonaDTO toDtoPersonaNumeroDocumento(Persona persona);
}
