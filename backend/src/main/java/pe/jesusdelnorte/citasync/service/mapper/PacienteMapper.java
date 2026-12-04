package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.Aseguradora;
import pe.jesusdelnorte.citasync.domain.Paciente;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.service.dto.AseguradoraDTO;
import pe.jesusdelnorte.citasync.service.dto.PacienteDTO;
import pe.jesusdelnorte.citasync.service.dto.PersonaDTO;

/**
 * Mapper for the entity {@link Paciente} and its DTO {@link PacienteDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface PacienteMapper extends EntityMapper<PacienteDTO, Paciente> {
    @Mapping(target = "persona", source = "persona", qualifiedByName = "personaNumeroDocumento")
    @Mapping(target = "aseguradora", source = "aseguradora", qualifiedByName = "aseguradoraNombre")
    PacienteDTO toDto(Paciente s);

    @Named("personaNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    PersonaDTO toDtoPersonaNumeroDocumento(Persona persona);

    @Named("aseguradoraNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    AseguradoraDTO toDtoAseguradoraNombre(Aseguradora aseguradora);
}
