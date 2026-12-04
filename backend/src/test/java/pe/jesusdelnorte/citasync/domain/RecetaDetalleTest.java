package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.AtencionMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.RecetaDetalleTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class RecetaDetalleTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecetaDetalle.class);
        RecetaDetalle recetaDetalle1 = getRecetaDetalleSample1();
        RecetaDetalle recetaDetalle2 = new RecetaDetalle();
        assertThat(recetaDetalle1).isNotEqualTo(recetaDetalle2);

        recetaDetalle2.setId(recetaDetalle1.getId());
        assertThat(recetaDetalle1).isEqualTo(recetaDetalle2);

        recetaDetalle2 = getRecetaDetalleSample2();
        assertThat(recetaDetalle1).isNotEqualTo(recetaDetalle2);
    }

    @Test
    void atencionTest() {
        RecetaDetalle recetaDetalle = getRecetaDetalleRandomSampleGenerator();
        AtencionMedica atencionMedicaBack = getAtencionMedicaRandomSampleGenerator();

        recetaDetalle.setAtencion(atencionMedicaBack);
        assertThat(recetaDetalle.getAtencion()).isEqualTo(atencionMedicaBack);

        recetaDetalle.atencion(null);
        assertThat(recetaDetalle.getAtencion()).isNull();
    }
}
