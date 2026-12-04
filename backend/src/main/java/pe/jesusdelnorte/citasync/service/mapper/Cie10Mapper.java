package pe.jesusdelnorte.citasync.service.mapper;

import org.mapstruct.*;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.service.dto.Cie10DTO;

/**
 * Mapper for the entity {@link Cie10} and its DTO {@link Cie10DTO}.
 */
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface Cie10Mapper extends EntityMapper<Cie10DTO, Cie10> {}
