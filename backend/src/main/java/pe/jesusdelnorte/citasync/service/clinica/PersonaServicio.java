package pe.jesusdelnorte.citasync.service.clinica;

import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoDocumento;
import pe.jesusdelnorte.citasync.repository.PersonaRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.DatosEditables;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.DatosPersonaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.PersonaResponseDto;

/**
 * Una persona se registra una sola vez por documento y se reutiliza como paciente, médico o usuario.
 */
@Service
@Transactional
public class PersonaServicio {

    private final PersonaRepository personaRepository;

    public PersonaServicio(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Transactional(readOnly = true)
    public Optional<Persona> buscarPorDocumento(TipoDocumento tipoDocumento, String numeroDocumento) {
        return personaRepository.findOneByTipoDocumentoAndNumeroDocumento(tipoDocumento, numeroDocumento.trim());
    }

    public Persona obtenerOCrear(DatosPersonaDto dto) {
        return buscarPorDocumento(dto.tipoDocumento(), dto.numeroDocumento()).orElseGet(() -> {
            Persona persona = new Persona().tipoDocumento(dto.tipoDocumento()).numeroDocumento(dto.numeroDocumento().trim());
            asignar(persona, dto);
            return personaRepository.saveAndFlush(persona);
        });
    }

    public Persona actualizar(Persona persona, DatosEditables dto) {
        asignar(persona, dto);
        return personaRepository.saveAndFlush(persona);
    }

    public static String nombreCompleto(Persona persona) {
        return (persona.getNombres() + " " + persona.getApellidos()).trim();
    }

    public static PersonaResponseDto map(Persona p) {
        return new PersonaResponseDto(
            p.getId(),
            p.getTipoDocumento(),
            p.getNumeroDocumento(),
            p.getNombres(),
            p.getApellidos(),
            nombreCompleto(p),
            p.getFechaNacimiento() == null ? null : p.getFechaNacimiento().atStartOfDay(),
            p.getSexo(),
            p.getTelefono(),
            p.getEmail(),
            p.getDireccion(),
            Auditoria.de(p)
        );
    }

    private static void asignar(Persona persona, DatosEditables dto) {
        persona.setNombres(dto.nombres().trim());
        persona.setApellidos(dto.apellidos().trim());
        persona.setFechaNacimiento(dto.fechaNacimiento());
        persona.setSexo(dto.sexo());
        persona.setTelefono(Texto.limpiar(dto.telefono()));
        persona.setEmail(Texto.limpiar(dto.email()));
        persona.setDireccion(Texto.limpiar(dto.direccion()));
    }
}
