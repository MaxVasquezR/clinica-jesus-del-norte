package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.PersonaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.RolTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.UsuarioTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class UsuarioTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Usuario.class);
        Usuario usuario1 = getUsuarioSample1();
        Usuario usuario2 = new Usuario();
        assertThat(usuario1).isNotEqualTo(usuario2);

        usuario2.setId(usuario1.getId());
        assertThat(usuario1).isEqualTo(usuario2);

        usuario2 = getUsuarioSample2();
        assertThat(usuario1).isNotEqualTo(usuario2);
    }

    @Test
    void personaTest() {
        Usuario usuario = getUsuarioRandomSampleGenerator();
        Persona personaBack = getPersonaRandomSampleGenerator();

        usuario.setPersona(personaBack);
        assertThat(usuario.getPersona()).isEqualTo(personaBack);

        usuario.persona(null);
        assertThat(usuario.getPersona()).isNull();
    }

    @Test
    void rolTest() {
        Usuario usuario = getUsuarioRandomSampleGenerator();
        Rol rolBack = getRolRandomSampleGenerator();

        usuario.setRol(rolBack);
        assertThat(usuario.getRol()).isEqualTo(rolBack);

        usuario.rol(null);
        assertThat(usuario.getRol()).isNull();
    }
}
