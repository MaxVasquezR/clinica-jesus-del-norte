package pe.jesusdelnorte.citasync.service.clinica;

import java.util.Locale;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Aseguradora;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.repository.AseguradoraRepository;
import pe.jesusdelnorte.citasync.repository.Cie10Repository;
import pe.jesusdelnorte.citasync.repository.EspecialidadRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.ActualizarCie10Dto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.ActualizarEspecialidadDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.AseguradoraDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.AseguradoraResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.Cie10ResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.CrearCie10Dto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.CrearEspecialidadDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.EspecialidadResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;

/**
 * Catálogos de Administración: especialidades (con su tarifa), aseguradoras y diagnósticos CIE-10.
 * Dar de baja es lógico (activo = false): las citas y atenciones ya registradas los siguen referenciando.
 */
@Service
@Transactional
public class CatalogoServicio {

    private final EspecialidadRepository especialidadRepository;
    private final AseguradoraRepository aseguradoraRepository;
    private final Cie10Repository cie10Repository;

    public CatalogoServicio(
        EspecialidadRepository especialidadRepository,
        AseguradoraRepository aseguradoraRepository,
        Cie10Repository cie10Repository
    ) {
        this.especialidadRepository = especialidadRepository;
        this.aseguradoraRepository = aseguradoraRepository;
        this.cie10Repository = cie10Repository;
    }

    // ---------- Especialidades ----------

    @Transactional(readOnly = true)
    public PagedResult<EspecialidadResponseDto> listarEspecialidades(int page, int size) {
        return Paginador.crear(
            especialidadRepository.findAll(Paginador.solicitud(page, size, Sort.by("id"))),
            CatalogoServicio::mapEspecialidad
        );
    }

    @Transactional(readOnly = true)
    public EspecialidadResponseDto obtenerEspecialidad(Long id) {
        return mapEspecialidad(especialidad(id));
    }

    public EspecialidadResponseDto crearEspecialidad(CrearEspecialidadDto dto) {
        String nombre = dto.nombre().trim();
        if (especialidadRepository.existsByNombre(nombre)) {
            throw especialidadRepetida(nombre);
        }
        Especialidad especialidad = new Especialidad()
            .nombre(nombre)
            .descripcion(Texto.limpiar(dto.descripcion()))
            .precioBase(dto.precioBase())
            .activo(dto.activo());
        return mapEspecialidad(especialidadRepository.saveAndFlush(especialidad));
    }

    public EspecialidadResponseDto actualizarEspecialidad(Long id, ActualizarEspecialidadDto dto) {
        Especialidad especialidad = especialidad(id);
        String nombre = dto.nombre().trim();
        if (especialidadRepository.existsByNombreAndIdNot(nombre, id)) {
            throw especialidadRepetida(nombre);
        }
        // Las citas ya reservadas conservan su precioConsulta aunque cambie la tarifa.
        especialidad.setNombre(nombre);
        especialidad.setDescripcion(Texto.limpiar(dto.descripcion()));
        especialidad.setPrecioBase(dto.precioBase());
        especialidad.setActivo(dto.activo());
        return mapEspecialidad(especialidadRepository.saveAndFlush(especialidad));
    }

    public void eliminarEspecialidad(Long id) {
        Especialidad especialidad = especialidad(id);
        especialidad.setActivo(false);
        especialidadRepository.saveAndFlush(especialidad);
    }

    private Especialidad especialidad(Long id) {
        return especialidadRepository
            .findById(id)
            .orElseThrow(() -> new NoEncontradoException("No se encontró la especialidad con ID " + id + "."));
    }

    private static ConflictoException especialidadRepetida(String nombre) {
        return new ConflictoException("Ya existe una especialidad con el nombre '" + nombre + "'.");
    }

    static EspecialidadResponseDto mapEspecialidad(Especialidad e) {
        return new EspecialidadResponseDto(e.getId(), e.getNombre(), e.getDescripcion(), e.getPrecioBase(), e.getActivo(), Auditoria.de(e));
    }

    // ---------- Aseguradoras ----------

    @Transactional(readOnly = true)
    public PagedResult<AseguradoraResponseDto> listarAseguradoras(int page, int size) {
        return Paginador.crear(
            aseguradoraRepository.findAll(Paginador.solicitud(page, size, Sort.by("id"))),
            CatalogoServicio::mapAseguradora
        );
    }

    @Transactional(readOnly = true)
    public AseguradoraResponseDto obtenerAseguradora(Long id) {
        return mapAseguradora(aseguradora(id));
    }

    public AseguradoraResponseDto crearAseguradora(AseguradoraDto dto) {
        String nombre = dto.nombre().trim();
        if (aseguradoraRepository.existsByNombre(nombre)) {
            throw aseguradoraRepetida(nombre);
        }
        return mapAseguradora(aseguradoraRepository.saveAndFlush(new Aseguradora().nombre(nombre).activo(dto.activo())));
    }

    public AseguradoraResponseDto actualizarAseguradora(Long id, AseguradoraDto dto) {
        Aseguradora aseguradora = aseguradora(id);
        String nombre = dto.nombre().trim();
        if (aseguradoraRepository.existsByNombreAndIdNot(nombre, id)) {
            throw aseguradoraRepetida(nombre);
        }
        aseguradora.setNombre(nombre);
        aseguradora.setActivo(dto.activo());
        return mapAseguradora(aseguradoraRepository.saveAndFlush(aseguradora));
    }

    public void eliminarAseguradora(Long id) {
        Aseguradora aseguradora = aseguradora(id);
        aseguradora.setActivo(false);
        aseguradoraRepository.saveAndFlush(aseguradora);
    }

    private Aseguradora aseguradora(Long id) {
        return aseguradoraRepository
            .findById(id)
            .orElseThrow(() -> new NoEncontradoException("No se encontró la aseguradora con ID " + id + "."));
    }

    private static ConflictoException aseguradoraRepetida(String nombre) {
        return new ConflictoException("Ya existe una aseguradora con el nombre '" + nombre + "'.");
    }

    private static AseguradoraResponseDto mapAseguradora(Aseguradora a) {
        return new AseguradoraResponseDto(a.getId(), a.getNombre(), a.getActivo(), Auditoria.de(a));
    }

    // ---------- Diagnósticos CIE-10 ----------

    /** Busca por código o descripción sin distinguir mayúsculas. */
    @Transactional(readOnly = true)
    public PagedResult<Cie10ResponseDto> listarCie10(int page, int size, String buscar) {
        String texto = Texto.limpiar(buscar);
        var solicitud = Paginador.solicitud(page, size, Sort.by("codigo"));
        var pagina = texto == null ? cie10Repository.findAll(solicitud) : cie10Repository.buscar(texto, solicitud);
        return Paginador.crear(pagina, CatalogoServicio::mapCie10);
    }

    @Transactional(readOnly = true)
    public Cie10ResponseDto obtenerCie10(Long id) {
        return mapCie10(cie10(id));
    }

    public Cie10ResponseDto crearCie10(CrearCie10Dto dto) {
        String codigo = dto.codigo().trim().toUpperCase(Locale.ROOT);
        if (cie10Repository.existsByCodigo(codigo)) {
            throw new ConflictoException("El código CIE-10 " + codigo + " ya está registrado.");
        }
        Cie10 cie10 = new Cie10().codigo(codigo).descripcion(dto.descripcion().trim()).activo(dto.activo());
        return mapCie10(cie10Repository.saveAndFlush(cie10));
    }

    public Cie10ResponseDto actualizarCie10(Long id, ActualizarCie10Dto dto) {
        Cie10 cie10 = cie10(id);
        cie10.setDescripcion(dto.descripcion().trim());
        cie10.setActivo(dto.activo());
        return mapCie10(cie10Repository.saveAndFlush(cie10));
    }

    public void eliminarCie10(Long id) {
        Cie10 cie10 = cie10(id);
        cie10.setActivo(false);
        cie10Repository.saveAndFlush(cie10);
    }

    private Cie10 cie10(Long id) {
        return cie10Repository
            .findById(id)
            .orElseThrow(() -> new NoEncontradoException("No se encontró el diagnóstico CIE-10 con ID " + id + "."));
    }

    private static Cie10ResponseDto mapCie10(Cie10 c) {
        return new Cie10ResponseDto(c.getId(), c.getCodigo(), c.getDescripcion(), c.getActivo(), Auditoria.de(c));
    }
}
