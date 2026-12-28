package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ApellidoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ApellidoDTO.class);
        ApellidoDTO apellidoDTO1 = new ApellidoDTO();
        apellidoDTO1.setId(1L);
        ApellidoDTO apellidoDTO2 = new ApellidoDTO();
        assertThat(apellidoDTO1).isNotEqualTo(apellidoDTO2);
        apellidoDTO2.setId(apellidoDTO1.getId());
        assertThat(apellidoDTO1).isEqualTo(apellidoDTO2);
        apellidoDTO2.setId(2L);
        assertThat(apellidoDTO1).isNotEqualTo(apellidoDTO2);
        apellidoDTO1.setId(null);
        assertThat(apellidoDTO1).isNotEqualTo(apellidoDTO2);
    }
}
