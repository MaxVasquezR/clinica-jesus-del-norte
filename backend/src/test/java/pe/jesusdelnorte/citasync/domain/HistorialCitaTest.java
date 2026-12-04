package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.CitaMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.HistorialCitaTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class HistorialCitaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HistorialCita.class);
        HistorialCita historialCita1 = getHistorialCitaSample1();
        HistorialCita historialCita2 = new HistorialCita();
        assertThat(historialCita1).isNotEqualTo(historialCita2);

        historialCita2.setId(historialCita1.getId());
        assertThat(historialCita1).isEqualTo(historialCita2);

        historialCita2 = getHistorialCitaSample2();
        assertThat(historialCita1).isNotEqualTo(historialCita2);
    }

    @Test
    void citaTest() {
        HistorialCita historialCita = getHistorialCitaRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        historialCita.setCita(citaMedicaBack);
        assertThat(historialCita.getCita()).isEqualTo(citaMedicaBack);

        historialCita.cita(null);
        assertThat(historialCita.getCita()).isNull();
    }
}
