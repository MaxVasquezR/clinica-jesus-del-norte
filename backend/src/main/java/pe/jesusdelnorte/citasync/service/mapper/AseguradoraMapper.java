package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.Aseguradora;
import pe.jesusdelnorte.citasync.service.dto.AseguradoraDTO;

/**
 * Mapper for the entity {@link Aseguradora} and its DTO {@link AseguradoraDTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AseguradoraMapper extends EntityMapper<AseguradoraDTO, Aseguradora> {}
