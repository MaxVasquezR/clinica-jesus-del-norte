package pe.jesusdelnorte.citasync.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class CitaMedicaCriteriaTest {

    @Test
    void newCitaMedicaCriteriaHasAllFiltersNullTest() {
        var citaMedicaCriteria = new CitaMedicaCriteria();
        assertThat(citaMedicaCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void citaMedicaCriteriaFluentMethodsCreatesFiltersTest() {
        var citaMedicaCriteria = new CitaMedicaCriteria();

        setAllFilters(citaMedicaCriteria);

        assertThat(citaMedicaCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void citaMedicaCriteriaCopyCreatesNullFilterTest() {
        var citaMedicaCriteria = new CitaMedicaCriteria();
        var copy = citaMedicaCriteria.copy();

        assertThat(citaMedicaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(citaMedicaCriteria)
        );
    }

    @Test
    void citaMedicaCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var citaMedicaCriteria = new CitaMedicaCriteria();
        setAllFilters(citaMedicaCriteria);

        var copy = citaMedicaCriteria.copy();

        assertThat(citaMedicaCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(citaMedicaCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var citaMedicaCriteria = new CitaMedicaCriteria();

        assertThat(citaMedicaCriteria).hasToString("CitaMedicaCriteria{}");
    }

    private static void setAllFilters(CitaMedicaCriteria citaMedicaCriteria) {
        citaMedicaCriteria.id();
        citaMedicaCriteria.codigoCita();
        citaMedicaCriteria.fechaHoraCita();
        citaMedicaCriteria.motivoConsulta();
        citaMedicaCriteria.precioConsulta();
        citaMedicaCriteria.estado();
        citaMedicaCriteria.fechaHoraLlegada();
        citaMedicaCriteria.observacionCancelacion();
        citaMedicaCriteria.fechaCreacion();
        citaMedicaCriteria.usuarioCreacion();
        citaMedicaCriteria.fechaActualizacion();
        citaMedicaCriteria.usuarioActualizacion();
        citaMedicaCriteria.historialCitaId();
        citaMedicaCriteria.pagoId();
        citaMedicaCriteria.pacienteId();
        citaMedicaCriteria.medicoId();
        citaMedicaCriteria.especialidadId();
        citaMedicaCriteria.triajeId();
        citaMedicaCriteria.atencionId();
        citaMedicaCriteria.distinct();
    }

    private static Condition<CitaMedicaCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCodigoCita()) &&
                condition.apply(criteria.getFechaHoraCita()) &&
                condition.apply(criteria.getMotivoConsulta()) &&
                condition.apply(criteria.getPrecioConsulta()) &&
                condition.apply(criteria.getEstado()) &&
                condition.apply(criteria.getFechaHoraLlegada()) &&
                condition.apply(criteria.getObservacionCancelacion()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getUsuarioCreacion()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getUsuarioActualizacion()) &&
                condition.apply(criteria.getHistorialCitaId()) &&
                condition.apply(criteria.getPagoId()) &&
                condition.apply(criteria.getPacienteId()) &&
                condition.apply(criteria.getMedicoId()) &&
                condition.apply(criteria.getEspecialidadId()) &&
                condition.apply(criteria.getTriajeId()) &&
                condition.apply(criteria.getAtencionId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<CitaMedicaCriteria> copyFiltersAre(CitaMedicaCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCodigoCita(), copy.getCodigoCita()) &&
                condition.apply(criteria.getFechaHoraCita(), copy.getFechaHoraCita()) &&
                condition.apply(criteria.getMotivoConsulta(), copy.getMotivoConsulta()) &&
                condition.apply(criteria.getPrecioConsulta(), copy.getPrecioConsulta()) &&
                condition.apply(criteria.getEstado(), copy.getEstado()) &&
                condition.apply(criteria.getFechaHoraLlegada(), copy.getFechaHoraLlegada()) &&
                condition.apply(criteria.getObservacionCancelacion(), copy.getObservacionCancelacion()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getUsuarioCreacion(), copy.getUsuarioCreacion()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getUsuarioActualizacion(), copy.getUsuarioActualizacion()) &&
                condition.apply(criteria.getHistorialCitaId(), copy.getHistorialCitaId()) &&
                condition.apply(criteria.getPagoId(), copy.getPagoId()) &&
                condition.apply(criteria.getPacienteId(), copy.getPacienteId()) &&
                condition.apply(criteria.getMedicoId(), copy.getMedicoId()) &&
                condition.apply(criteria.getEspecialidadId(), copy.getEspecialidadId()) &&
                condition.apply(criteria.getTriajeId(), copy.getTriajeId()) &&
                condition.apply(criteria.getAtencionId(), copy.getAtencionId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
