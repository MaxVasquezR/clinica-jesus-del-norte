package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.AseguradoraTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class AseguradoraTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Aseguradora.class);
        Aseguradora aseguradora1 = getAseguradoraSample1();
        Aseguradora aseguradora2 = new Aseguradora();
        assertThat(aseguradora1).isNotEqualTo(aseguradora2);

        aseguradora2.setId(aseguradora1.getId());
        assertThat(aseguradora1).isEqualTo(aseguradora2);

        aseguradora2 = getAseguradoraSample2();
        assertThat(aseguradora1).isNotEqualTo(aseguradora2);
    }
}
