package pe.jesusdelnorte.citasync.service.clinica;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.PagoTransaccion;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.MetodoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoComprobante;
import pe.jesusdelnorte.citasync.repository.PagoTransaccionRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CambiarEstadoPagoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearPagoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.PagoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Pagos de una cita con boleta o factura. Una cita tiene como máximo un pago Pagado vigente.
 */
@Service
@Transactional
public class PagoServicio {

    private static final DateTimeFormatter YYYYMMDD = DateTimeFormatter.ofPattern("yyyyMMdd");

    private final PagoTransaccionRepository pagoTransaccionRepository;
    private final CitaFlujo flujo;

    public PagoServicio(PagoTransaccionRepository pagoTransaccionRepository, CitaFlujo flujo) {
        this.pagoTransaccionRepository = pagoTransaccionRepository;
        this.flujo = flujo;
    }

    @Transactional(readOnly = true)
    public List<PagoResponseDto> listar(Long citaId) {
        flujo.obtener(citaId);
        return pagoTransaccionRepository.findAllByCitaIdOrderById(citaId).stream().map(PagoServicio::map).toList();
    }

    public PagoResponseDto registrar(Long citaId, CrearPagoDto dto) {
        CitaMedica cita = flujo.obtener(citaId);

        if (cita.getEstado() == EstadoCita.CANCELADA || cita.getEstado() == EstadoCita.NO_ASISTIO) {
            throw new ReglaNegocioException(
                "No se puede registrar el pago de una cita en estado " + Enumeraciones.nombre(cita.getEstado()) + "."
            );
        }
        pagoTransaccionRepository.findFirstByCitaIdAndEstadoPago(citaId, EstadoPago.PAGADO).ifPresent(vigente -> {
            throw new ConflictoException(
                "La cita ya tiene el pago vigente " + vigente.getCodigoTransaccion() + ". Anúlelo antes de registrar otro."
            );
        });

        LocalDateTime ahora = Horas.ahora();
        boolean esFactura = dto.tipoComprobante() == TipoComprobante.FACTURA;
        String numeroComprobante = esFactura
            ? "F001-%06d".formatted(pagoTransaccionRepository.countByTipoComprobante(TipoComprobante.FACTURA) + 1)
            : "B001-%06d".formatted(pagoTransaccionRepository.countByTipoComprobante(TipoComprobante.BOLETA) + 1);

        PagoTransaccion pago = new PagoTransaccion()
            .cita(cita)
            .codigoTransaccion("TXN-%s-%05d".formatted(ahora.format(YYYYMMDD), pagoTransaccionRepository.count() + 1))
            .montoTotal(dto.montoTotal())
            .metodoPago(dto.metodoPago())
            .estadoPago(EstadoPago.PAGADO)
            .numeroOperacion(dto.metodoPago() == MetodoPago.EFECTIVO ? null : Texto.limpiar(dto.numeroOperacion()))
            .tipoComprobante(dto.tipoComprobante())
            .numeroComprobante(numeroComprobante)
            .rucCliente(esFactura ? dto.rucCliente() : null)
            .razonSocialCliente(esFactura ? Texto.limpiar(dto.razonSocialCliente()) : null)
            .fechaHoraPago(Horas.instante(ahora));

        return map(pagoTransaccionRepository.saveAndFlush(pago));
    }

    public PagoResponseDto cambiarEstado(Long citaId, Long pagoId, CambiarEstadoPagoDto dto) {
        flujo.obtener(citaId);
        PagoTransaccion pago = pagoTransaccionRepository
            .findById(pagoId)
            .filter(p -> p.getCita().getId().equals(citaId))
            .orElseThrow(() -> new NoEncontradoException("La cita " + citaId + " no tiene el pago con ID " + pagoId + "."));

        if (dto.estado() != EstadoPago.ANULADO && dto.estado() != EstadoPago.REEMBOLSADO) {
            throw new ReglaNegocioException("Un pago registrado solo puede pasar a Anulado o Reembolsado.");
        }
        if (pago.getEstadoPago() != EstadoPago.PAGADO) {
            throw new ReglaNegocioException("El pago ya está " + Enumeraciones.nombre(pago.getEstadoPago()) + ".");
        }

        pago.setEstadoPago(dto.estado());
        pago.setMotivoAnulacion(dto.motivo().trim());
        return map(pagoTransaccionRepository.saveAndFlush(pago));
    }

    private static PagoResponseDto map(PagoTransaccion p) {
        return new PagoResponseDto(
            p.getId(),
            p.getCita().getId(),
            p.getCodigoTransaccion(),
            p.getMontoTotal(),
            p.getMetodoPago(),
            p.getEstadoPago(),
            p.getNumeroOperacion(),
            p.getTipoComprobante(),
            p.getNumeroComprobante(),
            p.getRucCliente(),
            p.getRazonSocialCliente(),
            p.getMotivoAnulacion(),
            Horas.local(p.getFechaHoraPago()),
            Auditoria.de(p)
        );
    }
}
