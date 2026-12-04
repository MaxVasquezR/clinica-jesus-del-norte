package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class PagoTransaccionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PagoTransaccionDTO.class);
        PagoTransaccionDTO pagoTransaccionDTO1 = new PagoTransaccionDTO();
        pagoTransaccionDTO1.setId(1L);
        PagoTransaccionDTO pagoTransaccionDTO2 = new PagoTransaccionDTO();
        assertThat(pagoTransaccionDTO1).isNotEqualTo(pagoTransaccionDTO2);
        pagoTransaccionDTO2.setId(pagoTransaccionDTO1.getId());
        assertThat(pagoTransaccionDTO1).isEqualTo(pagoTransaccionDTO2);
        pagoTransaccionDTO2.setId(2L);
        assertThat(pagoTransaccionDTO1).isNotEqualTo(pagoTransaccionDTO2);
        pagoTransaccionDTO1.setId(null);
        assertThat(pagoTransaccionDTO1).isNotEqualTo(pagoTransaccionDTO2);
    }
}
