package pe.jesusdelnorte.citasync.service.clinica;

import java.util.function.Function;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;

/**
 * Pagina con los mismos límites en todos los listados: page desde 0 y size entre 1 y 100.
 * La base cuenta y trae solo la página pedida.
 */
public final class Paginador {

    private static final int TAMANIO_MAXIMO = 100;

    private Paginador() {}

    public static Pageable solicitud(int page, int size, Sort orden) {
        return PageRequest.of(Math.max(page, 0), Math.clamp(size, 1, TAMANIO_MAXIMO), orden);
    }

    public static <E, D> PagedResult<D> crear(Page<E> pagina, Function<E, D> map) {
        return new PagedResult<>(
            pagina.getContent().stream().map(map).toList(),
            pagina.getNumber(),
            pagina.getSize(),
            pagina.getTotalElements(),
            pagina.getTotalPages()
        );
    }
}
