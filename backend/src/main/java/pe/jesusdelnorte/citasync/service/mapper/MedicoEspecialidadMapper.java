package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.MedicoEspecialidad;
import pe.jesusdelnorte.citasync.service.dto.EspecialidadDTO;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;
import pe.jesusdelnorte.citasync.service.dto.MedicoEspecialidadDTO;

/**
 * Mapper for the entity {@link MedicoEspecialidad} and its DTO {@link MedicoEspecialidadDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface MedicoEspecialidadMapper extends EntityMapper<MedicoEspecialidadDTO, MedicoEspecialidad> {
    @Mapping(target = "medico", source = "medico", qualifiedByName = "medicoCodigoColegiatura")
    @Mapping(target = "especialidad", source = "especialidad", qualifiedByName = "especialidadNombre")
    MedicoEspecialidadDTO toDto(MedicoEspecialidad s);

    @Named("medicoCodigoColegiatura")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoColegiatura", source = "codigoColegiatura")
    MedicoDTO toDtoMedicoCodigoColegiatura(Medico medico);

    @Named("especialidadNombre")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "nombre", source = "nombre")
    EspecialidadDTO toDtoEspecialidadNombre(Especialidad especialidad);
}
