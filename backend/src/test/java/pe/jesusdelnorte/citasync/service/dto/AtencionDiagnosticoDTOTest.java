package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class AtencionDiagnosticoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AtencionDiagnosticoDTO.class);
        AtencionDiagnosticoDTO atencionDiagnosticoDTO1 = new AtencionDiagnosticoDTO();
        atencionDiagnosticoDTO1.setId(1L);
        AtencionDiagnosticoDTO atencionDiagnosticoDTO2 = new AtencionDiagnosticoDTO();
        assertThat(atencionDiagnosticoDTO1).isNotEqualTo(atencionDiagnosticoDTO2);
        atencionDiagnosticoDTO2.setId(atencionDiagnosticoDTO1.getId());
        assertThat(atencionDiagnosticoDTO1).isEqualTo(atencionDiagnosticoDTO2);
        atencionDiagnosticoDTO2.setId(2L);
        assertThat(atencionDiagnosticoDTO1).isNotEqualTo(atencionDiagnosticoDTO2);
        atencionDiagnosticoDTO1.setId(null);
        assertThat(atencionDiagnosticoDTO1).isNotEqualTo(atencionDiagnosticoDTO2);
    }
}
