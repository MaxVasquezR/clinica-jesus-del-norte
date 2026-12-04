package pe.jesusdelnorte.citasync.service;

import java.util.List;
import java.util.Optional;
import pe.jesusdelnorte.citasync.service.dto.PagoTransaccionDTO;

/**
 * Service Interface for managing {@link pe.jesusdelnorte.citasync.domain.PagoTransaccion}.
 */
public interface PagoTransaccionService {
    /**
     * Save a pagoTransaccion.
     *
     * @param pagoTransaccionDTO the entity to save.
     * @return the persisted entity.
     */
    PagoTransaccionDTO save(PagoTransaccionDTO pagoTransaccionDTO);

    /**
     * Updates a pagoTransaccion.
     *
     * @param pagoTransaccionDTO the entity to update.
     * @return the persisted entity.
     */
    PagoTransaccionDTO update(PagoTransaccionDTO pagoTransaccionDTO);

    /**
     * Partially updates a pagoTransaccion.
     *
     * @param pagoTransaccionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<PagoTransaccionDTO> partialUpdate(PagoTransaccionDTO pagoTransaccionDTO);

    /**
     * Get all the pagoTransaccions.
     *
     * @return the list of entities.
     */
    List<PagoTransaccionDTO> findAll();

    /**
     * Get all the pagoTransaccions with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    List<PagoTransaccionDTO> findAllWithEagerRelationships();

    /**
     * Get the "id" pagoTransaccion.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<PagoTransaccionDTO> findOne(Long id);

    /**
     * Delete the "id" pagoTransaccion.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
