package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.AtencionDiagnosticoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.AtencionMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.Cie10TestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class AtencionDiagnosticoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AtencionDiagnostico.class);
        AtencionDiagnostico atencionDiagnostico1 = getAtencionDiagnosticoSample1();
        AtencionDiagnostico atencionDiagnostico2 = new AtencionDiagnostico();
        assertThat(atencionDiagnostico1).isNotEqualTo(atencionDiagnostico2);

        atencionDiagnostico2.setId(atencionDiagnostico1.getId());
        assertThat(atencionDiagnostico1).isEqualTo(atencionDiagnostico2);

        atencionDiagnostico2 = getAtencionDiagnosticoSample2();
        assertThat(atencionDiagnostico1).isNotEqualTo(atencionDiagnostico2);
    }

    @Test
    void cie10Test() {
        AtencionDiagnostico atencionDiagnostico = getAtencionDiagnosticoRandomSampleGenerator();
        Cie10 cie10Back = getCie10RandomSampleGenerator();

        atencionDiagnostico.setCie10(cie10Back);
        assertThat(atencionDiagnostico.getCie10()).isEqualTo(cie10Back);

        atencionDiagnostico.cie10(null);
        assertThat(atencionDiagnostico.getCie10()).isNull();
    }

    @Test
    void atencionTest() {
        AtencionDiagnostico atencionDiagnostico = getAtencionDiagnosticoRandomSampleGenerator();
        AtencionMedica atencionMedicaBack = getAtencionMedicaRandomSampleGenerator();

        atencionDiagnostico.setAtencion(atencionMedicaBack);
        assertThat(atencionDiagnostico.getAtencion()).isEqualTo(atencionMedicaBack);

        atencionDiagnostico.atencion(null);
        assertThat(atencionDiagnostico.getAtencion()).isNull();
    }
}
