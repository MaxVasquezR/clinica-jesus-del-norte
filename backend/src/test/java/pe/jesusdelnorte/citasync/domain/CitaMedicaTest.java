package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.AtencionMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.CitaMedicaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.EspecialidadTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.HistorialCitaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PacienteTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PagoTransaccionTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.TriajeTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class CitaMedicaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(CitaMedica.class);
        CitaMedica citaMedica1 = getCitaMedicaSample1();
        CitaMedica citaMedica2 = new CitaMedica();
        assertThat(citaMedica1).isNotEqualTo(citaMedica2);

        citaMedica2.setId(citaMedica1.getId());
        assertThat(citaMedica1).isEqualTo(citaMedica2);

        citaMedica2 = getCitaMedicaSample2();
        assertThat(citaMedica1).isNotEqualTo(citaMedica2);
    }

    @Test
    void historialCitaTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        HistorialCita historialCitaBack = getHistorialCitaRandomSampleGenerator();

        citaMedica.addHistorialCita(historialCitaBack);
        assertThat(citaMedica.getHistorialCitas()).containsOnly(historialCitaBack);
        assertThat(historialCitaBack.getCita()).isEqualTo(citaMedica);

        citaMedica.removeHistorialCita(historialCitaBack);
        assertThat(citaMedica.getHistorialCitas()).doesNotContain(historialCitaBack);
        assertThat(historialCitaBack.getCita()).isNull();

        citaMedica.historialCitas(new HashSet<>(Set.of(historialCitaBack)));
        assertThat(citaMedica.getHistorialCitas()).containsOnly(historialCitaBack);
        assertThat(historialCitaBack.getCita()).isEqualTo(citaMedica);

        citaMedica.setHistorialCitas(new HashSet<>());
        assertThat(citaMedica.getHistorialCitas()).doesNotContain(historialCitaBack);
        assertThat(historialCitaBack.getCita()).isNull();
    }

    @Test
    void pagoTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        PagoTransaccion pagoTransaccionBack = getPagoTransaccionRandomSampleGenerator();

        citaMedica.addPago(pagoTransaccionBack);
        assertThat(citaMedica.getPagos()).containsOnly(pagoTransaccionBack);
        assertThat(pagoTransaccionBack.getCita()).isEqualTo(citaMedica);

        citaMedica.removePago(pagoTransaccionBack);
        assertThat(citaMedica.getPagos()).doesNotContain(pagoTransaccionBack);
        assertThat(pagoTransaccionBack.getCita()).isNull();

        citaMedica.pagos(new HashSet<>(Set.of(pagoTransaccionBack)));
        assertThat(citaMedica.getPagos()).containsOnly(pagoTransaccionBack);
        assertThat(pagoTransaccionBack.getCita()).isEqualTo(citaMedica);

        citaMedica.setPagos(new HashSet<>());
        assertThat(citaMedica.getPagos()).doesNotContain(pagoTransaccionBack);
        assertThat(pagoTransaccionBack.getCita()).isNull();
    }

    @Test
    void pacienteTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Paciente pacienteBack = getPacienteRandomSampleGenerator();

        citaMedica.setPaciente(pacienteBack);
        assertThat(citaMedica.getPaciente()).isEqualTo(pacienteBack);

        citaMedica.paciente(null);
        assertThat(citaMedica.getPaciente()).isNull();
    }

    @Test
    void medicoTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Medico medicoBack = getMedicoRandomSampleGenerator();

        citaMedica.setMedico(medicoBack);
        assertThat(citaMedica.getMedico()).isEqualTo(medicoBack);

        citaMedica.medico(null);
        assertThat(citaMedica.getMedico()).isNull();
    }

    @Test
    void especialidadTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Especialidad especialidadBack = getEspecialidadRandomSampleGenerator();

        citaMedica.setEspecialidad(especialidadBack);
        assertThat(citaMedica.getEspecialidad()).isEqualTo(especialidadBack);

        citaMedica.especialidad(null);
        assertThat(citaMedica.getEspecialidad()).isNull();
    }

    @Test
    void triajeTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        Triaje triajeBack = getTriajeRandomSampleGenerator();

        citaMedica.setTriaje(triajeBack);
        assertThat(citaMedica.getTriaje()).isEqualTo(triajeBack);
        assertThat(triajeBack.getCita()).isEqualTo(citaMedica);

        citaMedica.triaje(null);
        assertThat(citaMedica.getTriaje()).isNull();
        assertThat(triajeBack.getCita()).isNull();
    }

    @Test
    void atencionTest() {
        CitaMedica citaMedica = getCitaMedicaRandomSampleGenerator();
        AtencionMedica atencionMedicaBack = getAtencionMedicaRandomSampleGenerator();

        citaMedica.setAtencion(atencionMedicaBack);
        assertThat(citaMedica.getAtencion()).isEqualTo(atencionMedicaBack);
        assertThat(atencionMedicaBack.getCita()).isEqualTo(citaMedica);

        citaMedica.atencion(null);
        assertThat(citaMedica.getAtencion()).isNull();
        assertThat(atencionMedicaBack.getCita()).isNull();
    }
}
