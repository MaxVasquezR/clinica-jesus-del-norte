package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.Cie10TestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class Cie10Test {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cie10.class);
        Cie10 cie101 = getCie10Sample1();
        Cie10 cie102 = new Cie10();
        assertThat(cie101).isNotEqualTo(cie102);

        cie102.setId(cie101.getId());
        assertThat(cie101).isEqualTo(cie102);

        cie102 = getCie10Sample2();
        assertThat(cie101).isNotEqualTo(cie102);
    }
}
