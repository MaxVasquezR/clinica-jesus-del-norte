package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.domain.Rol;
import pe.jesusdelnorte.citasync.domain.Usuario;
import pe.jesusdelnorte.citasync.service.dto.PersonaDTO;
import pe.jesusdelnorte.citasync.service.dto.RolDTO;
import pe.jesusdelnorte.citasync.service.dto.UsuarioDTO;

/**
 * Mapper for the entity {@link Usuario} and its DTO {@link UsuarioDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface UsuarioMapper extends EntityMapper<UsuarioDTO, Usuario> {
    @Mapping(target = "persona", source = "persona", qualifiedByName = "personaNumeroDocumento")
    @Mapping(target = "rol", source = "rol", qualifiedByName = "rolNombre")
    UsuarioDTO toDto(Usuario s);

    @Named("personaNumeroDocumento")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "numeroDocumento", source = "numeroDocumento")
    PersonaDTO toDtoPersonaNumeroDocumento(Persona persona);

    @Named("rolNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    RolDTO toDtoRolNombre(Rol rol);
}
