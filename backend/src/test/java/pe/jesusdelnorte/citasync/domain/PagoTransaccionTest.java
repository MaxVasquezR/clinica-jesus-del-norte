package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.CitaMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PagoTransaccionTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class PagoTransaccionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PagoTransaccion.class);
        PagoTransaccion pagoTransaccion1 = getPagoTransaccionSample1();
        PagoTransaccion pagoTransaccion2 = new PagoTransaccion();
        assertThat(pagoTransaccion1).isNotEqualTo(pagoTransaccion2);

        pagoTransaccion2.setId(pagoTransaccion1.getId());
        assertThat(pagoTransaccion1).isEqualTo(pagoTransaccion2);

        pagoTransaccion2 = getPagoTransaccionSample2();
        assertThat(pagoTransaccion1).isNotEqualTo(pagoTransaccion2);
    }

    @Test
    void citaTest() {
        PagoTransaccion pagoTransaccion = getPagoTransaccionRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        pagoTransaccion.setCita(citaMedicaBack);
        assertThat(pagoTransaccion.getCita()).isEqualTo(citaMedicaBack);

        pagoTransaccion.cita(null);
        assertThat(pagoTransaccion.getCita()).isNull();
    }
}
