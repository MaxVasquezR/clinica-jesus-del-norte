package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.Paciente;
import pe.jesusdelnorte.citasync.service.dto.CitaMedicaDTO;
import pe.jesusdelnorte.citasync.service.dto.EspecialidadDTO;
import pe.jesusdelnorte.citasync.service.dto.MedicoDTO;
import pe.jesusdelnorte.citasync.service.dto.PacienteDTO;

/**
 * Mapper for the entity {@link CitaMedica} and its DTO {@link CitaMedicaDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CitaMedicaMapper extends EntityMapper<CitaMedicaDTO, CitaMedica> {
    @Mapping(target = "paciente", source = "paciente", qualifiedByName = "pacienteCodigoPaciente")
    @Mapping(target = "medico", source = "medico", qualifiedByName = "medicoCodigoColegiatura")
    @Mapping(target = "especialidad", source = "especialidad", qualifiedByName = "especialidadNombre")
    CitaMedicaDTO toDto(CitaMedica s);

    @Named("pacienteCodigoPaciente")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "codigoPaciente", source = "codigoPaciente")
    PacienteDTO toDtoPacienteCodigoPaciente(Paciente paciente);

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
