package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.EspecialidadTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoEspecialidadTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class EspecialidadTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Especialidad.class);
        Especialidad especialidad1 = getEspecialidadSample1();
        Especialidad especialidad2 = new Especialidad();
        assertThat(especialidad1).isNotEqualTo(especialidad2);

        especialidad2.setId(especialidad1.getId());
        assertThat(especialidad1).isEqualTo(especialidad2);

        especialidad2 = getEspecialidadSample2();
        assertThat(especialidad1).isNotEqualTo(especialidad2);
    }

    @Test
    void medicoAsignadoTest() {
        Especialidad especialidad = getEspecialidadRandomSampleGenerator();
        MedicoEspecialidad medicoEspecialidadBack = getMedicoEspecialidadRandomSampleGenerator();

        especialidad.addMedicoAsignado(medicoEspecialidadBack);
        assertThat(especialidad.getMedicoAsignados()).containsOnly(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getEspecialidad()).isEqualTo(especialidad);

        especialidad.removeMedicoAsignado(medicoEspecialidadBack);
        assertThat(especialidad.getMedicoAsignados()).doesNotContain(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getEspecialidad()).isNull();

        especialidad.medicoAsignados(new HashSet<>(Set.of(medicoEspecialidadBack)));
        assertThat(especialidad.getMedicoAsignados()).containsOnly(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getEspecialidad()).isEqualTo(especialidad);

        especialidad.setMedicoAsignados(new HashSet<>());
        assertThat(especialidad.getMedicoAsignados()).doesNotContain(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getEspecialidad()).isNull();
    }
}
