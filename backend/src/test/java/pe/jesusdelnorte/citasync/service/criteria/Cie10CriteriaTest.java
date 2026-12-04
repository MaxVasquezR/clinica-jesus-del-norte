package pe.jesusdelnorte.citasync.service.criteria;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.Function;
import org.assertj.core.api.Condition;
import org.junit.jupiter.api.Test;

class Cie10CriteriaTest {

    @Test
    void newCie10CriteriaHasAllFiltersNullTest() {
        var cie10Criteria = new Cie10Criteria();
        assertThat(cie10Criteria).is(criteriaFiltersAre(Objects::isNull));
    }

    @Test
    void cie10CriteriaFluentMethodsCreatesFiltersTest() {
        var cie10Criteria = new Cie10Criteria();

        setAllFilters(cie10Criteria);

        assertThat(cie10Criteria).is(criteriaFiltersAre(Objects::nonNull));
    }

    @Test
    void cie10CriteriaCopyCreatesNullFilterTest() {
        var cie10Criteria = new Cie10Criteria();
        var copy = cie10Criteria.copy();

        assertThat(cie10Criteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::isNull)),
            criteria -> assertThat(criteria).isEqualTo(cie10Criteria)
        );
    }

    @Test
    void cie10CriteriaCopyDuplicatesEveryExistingFilterTest() {
        var cie10Criteria = new Cie10Criteria();
        setAllFilters(cie10Criteria);

        var copy = cie10Criteria.copy();

        assertThat(cie10Criteria).satisfies(
            criteria ->
                assertThat(criteria).is(copyFiltersAre(copy, (a, b) -> a == null || a instanceof Boolean ? a == b : a != b && a.equals(b))),
            criteria -> assertThat(criteria).isEqualTo(copy),
            criteria -> assertThat(criteria).hasSameHashCodeAs(copy)
        );

        assertThat(copy).satisfies(
            criteria -> assertThat(criteria).is(criteriaFiltersAre(Objects::nonNull)),
            criteria -> assertThat(criteria).isEqualTo(cie10Criteria)
        );
    }

    @Test
    void toStringVerifier() {
        var cie10Criteria = new Cie10Criteria();

        assertThat(cie10Criteria).hasToString("Cie10Criteria{}");
    }

    private static void setAllFilters(Cie10Criteria cie10Criteria) {
        cie10Criteria.id();
        cie10Criteria.codigo();
        cie10Criteria.descripcion();
        cie10Criteria.activo();
        cie10Criteria.fechaCreacion();
        cie10Criteria.usuarioCreacion();
        cie10Criteria.fechaActualizacion();
        cie10Criteria.usuarioActualizacion();
        cie10Criteria.distinct();
    }

    private static Condition<Cie10Criteria> criteriaFiltersAre(Function<Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId()) &&
                condition.apply(criteria.getCodigo()) &&
                condition.apply(criteria.getDescripcion()) &&
                condition.apply(criteria.getActivo()) &&
                condition.apply(criteria.getFechaCreacion()) &&
                condition.apply(criteria.getUsuarioCreacion()) &&
                condition.apply(criteria.getFechaActualizacion()) &&
                condition.apply(criteria.getUsuarioActualizacion()) &&
                condition.apply(criteria.getDistinct()),
            "every filter matches"
        );
    }

    private static Condition<Cie10Criteria> copyFiltersAre(Cie10Criteria copy, BiFunction<Object, Object, Boolean> condition) {
        return new Condition<>(
            criteria ->
                condition.apply(criteria.getId(), copy.getId()) &&
                condition.apply(criteria.getCodigo(), copy.getCodigo()) &&
                condition.apply(criteria.getDescripcion(), copy.getDescripcion()) &&
                condition.apply(criteria.getActivo(), copy.getActivo()) &&
                condition.apply(criteria.getFechaCreacion(), copy.getFechaCreacion()) &&
                condition.apply(criteria.getUsuarioCreacion(), copy.getUsuarioCreacion()) &&
                condition.apply(criteria.getFechaActualizacion(), copy.getFechaActualizacion()) &&
                condition.apply(criteria.getUsuarioActualizacion(), copy.getUsuarioActualizacion()) &&
                condition.apply(criteria.getDistinct(), copy.getDistinct()),
            "every filter matches"
        );
    }
}
