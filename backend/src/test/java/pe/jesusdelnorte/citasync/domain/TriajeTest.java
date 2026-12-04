package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.CitaMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.TriajeTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class TriajeTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Triaje.class);
        Triaje triaje1 = getTriajeSample1();
        Triaje triaje2 = new Triaje();
        assertThat(triaje1).isNotEqualTo(triaje2);

        triaje2.setId(triaje1.getId());
        assertThat(triaje1).isEqualTo(triaje2);

        triaje2 = getTriajeSample2();
        assertThat(triaje1).isNotEqualTo(triaje2);
    }

    @Test
    void citaTest() {
        Triaje triaje = getTriajeRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        triaje.setCita(citaMedicaBack);
        assertThat(triaje.getCita()).isEqualTo(citaMedicaBack);

        triaje.cita(null);
        assertThat(triaje.getCita()).isNull();
    }
}
