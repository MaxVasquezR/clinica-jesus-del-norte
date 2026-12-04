package pe.jesusdelnorte.citasync.service.clinica.dto;

import java.util.List;

/**
 * Respuesta paginada reutilizable.
 */
public record PagedResult<T>(List<T> items, int page, int size, long totalItems, int totalPages) {}
