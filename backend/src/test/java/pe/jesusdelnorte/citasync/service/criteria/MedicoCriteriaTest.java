package pe.jesusdelnorte.citasync.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class MedicoCriteriaTest {

    @Test
    void newMedicoCriteriaHasAllFiltersNullTest() {
        var medicoCriteria = new MedicoCriteria();
        assertThat(medicoCriteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void medicoCriteriaFluentMethodsCreatesFiltersTest() {
        var medicoCriteria = new MedicoCriteria();

        setAllFilters(medicoCriteria);

        assertThat(medicoCriteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void medicoCriteriaCopyCreatesNullFilterTest() {
        var medicoCriteria = new MedicoCriteria();
        var copy = medicoCriteria.copy();

        assertThat(medicoCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(medicoCriteria)
        );
    }

    @Test
    void medicoCriteriaCopyDuplicatesEveryExistingFilterTest() {
        var medicoCriteria = new MedicoCriteria();
        setAllFilters(medicoCriteria);

        var copy = medicoCriteria.copy();

        assertThat(medicoCriteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(medicoCriteria)
        );
    }

    @Test
    void toStringVerifier() {
        var medicoCriteria = new MedicoCriteria();

        assertThat(medicoCriteria).hasToString("MedicoCriteria{}");
    }

    private static void setAllFilters(MedicoCriteria medicoCriteria) {
        medicoCriteria.id();
        medicoCriteria.codigoColegiatura();
        medicoCriteria.rne();
        medicoCriteria.activo();
        medicoCriteria.fechaCreacion();
        medicoCriteria.usuarioCreacion();
        medicoCriteria.fechaActualizacion();
        medicoCriteria.usuarioActualizacion();
        medicoCriteria.personaId();
        medicoCriteria.especialidadAsignadaId();
        medicoCriteria.horarioId();
        medicoCriteria.distinct();
    }

    private static Condition<MedicoCriteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCodigoColegiatura()) &&
                condition.apply(criteria.getRne()) &&
                condition.apply(criteria.getActivo()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getUsuarioCreacion()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getUsuarioActualizacion()) &&
                condition.apply(criteria.getPersonaId()) &&
                condition.apply(criteria.getEspecialidadAsignadaId()) &&
                condition.apply(criteria.getHorarioId()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<MedicoCriteria> copyFiltersAre(MedicoCriteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCodigoColegiatura(), copy.getCodigoColegiatura()) &&
                condition.apply(criteria.getRne(), copy.getRne()) &&
                condition.apply(criteria.getActivo(), copy.getActivo()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getUsuarioCreacion(), copy.getUsuarioCreacion()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getUsuarioActualizacion(), copy.getUsuarioActualizacion()) &&
                condition.apply(criteria.getPersonaId(), copy.getPersonaId()) &&
                condition.apply(criteria.getEspecialidadAsignadaId(), copy.getEspecialidadAsignadaId()) &&
                condition.apply(criteria.getHorarioId(), copy.getHorarioId()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
