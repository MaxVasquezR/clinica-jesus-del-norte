package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.AtencionDiagnosticoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.AtencionMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.CitaMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.RecetaDetalleTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class AtencionMedicaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(AtencionMedica.class);
        AtencionMedica atencionMedica1 = getAtencionMedicaSample1();
        AtencionMedica atencionMedica2 = new AtencionMedica();
        assertThat(atencionMedica1).isNotEqualTo(atencionMedica2);

        atencionMedica2.setId(atencionMedica1.getId());
        assertThat(atencionMedica1).isEqualTo(atencionMedica2);

        atencionMedica2 = getAtencionMedicaSample2();
        assertThat(atencionMedica1).isNotEqualTo(atencionMedica2);
    }

    @Test
    void citaTest() {
        AtencionMedica atencionMedica = getAtencionMedicaRandomSampleGenerator();
        CitaMedica citaMedicaBack = getCitaMedicaRandomSampleGenerator();

        atencionMedica.setCita(citaMedicaBack);
        assertThat(atencionMedica.getCita()).isEqualTo(citaMedicaBack);

        atencionMedica.cita(null);
        assertThat(atencionMedica.getCita()).isNull();
    }

    @Test
    void diagnosticoTest() {
        AtencionMedica atencionMedica = getAtencionMedicaRandomSampleGenerator();
        AtencionDiagnostico atencionDiagnosticoBack = getAtencionDiagnosticoRandomSampleGenerator();

        atencionMedica.addDiagnostico(atencionDiagnosticoBack);
        assertThat(atencionMedica.getDiagnosticos()).containsOnly(atencionDiagnosticoBack);
        assertThat(atencionDiagnosticoBack.getAtencion()).isEqualTo(atencionMedica);

        atencionMedica.removeDiagnostico(atencionDiagnosticoBack);
        assertThat(atencionMedica.getDiagnosticos()).doesNotContain(atencionDiagnosticoBack);
        assertThat(atencionDiagnosticoBack.getAtencion()).isNull();

        atencionMedica.diagnosticos(new HashSet<>(Set.of(atencionDiagnosticoBack)));
        assertThat(atencionMedica.getDiagnosticos()).containsOnly(atencionDiagnosticoBack);
        assertThat(atencionDiagnosticoBack.getAtencion()).isEqualTo(atencionMedica);

        atencionMedica.setDiagnosticos(new HashSet<>());
        assertThat(atencionMedica.getDiagnosticos()).doesNotContain(atencionDiagnosticoBack);
        assertThat(atencionDiagnosticoBack.getAtencion()).isNull();
    }

    @Test
    void recetaDetalleTest() {
        AtencionMedica atencionMedica = getAtencionMedicaRandomSampleGenerator();
        RecetaDetalle recetaDetalleBack = getRecetaDetalleRandomSampleGenerator();

        atencionMedica.addRecetaDetalle(recetaDetalleBack);
        assertThat(atencionMedica.getRecetaDetalles()).containsOnly(recetaDetalleBack);
        assertThat(recetaDetalleBack.getAtencion()).isEqualTo(atencionMedica);

        atencionMedica.removeRecetaDetalle(recetaDetalleBack);
        assertThat(atencionMedica.getRecetaDetalles()).doesNotContain(recetaDetalleBack);
        assertThat(recetaDetalleBack.getAtencion()).isNull();

        atencionMedica.recetaDetalles(new HashSet<>(Set.of(recetaDetalleBack)));
        assertThat(atencionMedica.getRecetaDetalles()).containsOnly(recetaDetalleBack);
        assertThat(recetaDetalleBack.getAtencion()).isEqualTo(atencionMedica);

        atencionMedica.setRecetaDetalles(new HashSet<>());
        assertThat(atencionMedica.getRecetaDetalles()).doesNotContain(recetaDetalleBack);
        assertThat(recetaDetalleBack.getAtencion()).isNull();
    }
}
