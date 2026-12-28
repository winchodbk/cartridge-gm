package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EstiloJuegoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(EstiloJuegoDTO.class);
        EstiloJuegoDTO estiloJuegoDTO1 = new EstiloJuegoDTO();
        estiloJuegoDTO1.setId(1L);
        EstiloJuegoDTO estiloJuegoDTO2 = new EstiloJuegoDTO();
        assertThat(estiloJuegoDTO1).isNotEqualTo(estiloJuegoDTO2);
        estiloJuegoDTO2.setId(estiloJuegoDTO1.getId());
        assertThat(estiloJuegoDTO1).isEqualTo(estiloJuegoDTO2);
        estiloJuegoDTO2.setId(2L);
        assertThat(estiloJuegoDTO1).isNotEqualTo(estiloJuegoDTO2);
        estiloJuegoDTO1.setId(null);
        assertThat(estiloJuegoDTO1).isNotEqualTo(estiloJuegoDTO2);
    }
}
