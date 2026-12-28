package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class NombreDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(NombreDTO.class);
        NombreDTO nombreDTO1 = new NombreDTO();
        nombreDTO1.setId(1L);
        NombreDTO nombreDTO2 = new NombreDTO();
        assertThat(nombreDTO1).isNotEqualTo(nombreDTO2);
        nombreDTO2.setId(nombreDTO1.getId());
        assertThat(nombreDTO1).isEqualTo(nombreDTO2);
        nombreDTO2.setId(2L);
        assertThat(nombreDTO1).isNotEqualTo(nombreDTO2);
        nombreDTO1.setId(null);
        assertThat(nombreDTO1).isNotEqualTo(nombreDTO2);
    }
}
