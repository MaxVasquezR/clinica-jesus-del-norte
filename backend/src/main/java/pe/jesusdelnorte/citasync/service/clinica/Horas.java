package pe.jesusdelnorte.citasync.service.clinica;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import pe.jesusdelnorte.citasync.domain.enumeration.DiaSemana;

/**
 * Horas de la clínica. La base guarda instantes en UTC; la API recibe y devuelve la hora local de Lima,
 * y los horarios de los médicos son texto HH:mm.
 */
public final class Horas {

    public static final ZoneId ZONA = ZoneId.of("America/Lima");
    public static final DateTimeFormatter HH_MM = DateTimeFormatter.ofPattern("HH:mm");

    private Horas() {}

    public static LocalDateTime ahora() {
        return LocalDateTime.now(ZONA);
    }

    public static LocalDate hoy() {
        return LocalDate.now(ZONA);
    }

    public static LocalDateTime local(Instant instante) {
        return instante == null ? null : LocalDateTime.ofInstant(instante, ZONA).truncatedTo(ChronoUnit.MILLIS);
    }

    public static Instant instante(LocalDateTime local) {
        return local.atZone(ZONA).toInstant();
    }

    public static Instant inicioDelDia(LocalDate fecha) {
        return fecha.atStartOfDay(ZONA).toInstant();
    }

    /** Minutos desde las 00:00 de una hora HH:mm, para comparar bloques sin desbordar la medianoche. */
    public static int minutos(String hhmm) {
        LocalTime hora = LocalTime.parse(hhmm, HH_MM);
        return hora.getHour() * 60 + hora.getMinute();
    }

    public static int minutos(LocalDateTime fechaHora) {
        return fechaHora.getHour() * 60 + fechaHora.getMinute();
    }

    public static DiaSemana diaDe(LocalDateTime fecha) {
        return DiaSemana.values()[fecha.getDayOfWeek().getValue() - 1];
    }
}
