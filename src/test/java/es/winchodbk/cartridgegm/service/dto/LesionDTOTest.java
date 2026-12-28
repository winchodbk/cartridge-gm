package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LesionDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(LesionDTO.class);
        LesionDTO lesionDTO1 = new LesionDTO();
        lesionDTO1.setId(1L);
        LesionDTO lesionDTO2 = new LesionDTO();
        assertThat(lesionDTO1).isNotEqualTo(lesionDTO2);
        lesionDTO2.setId(lesionDTO1.getId());
        assertThat(lesionDTO1).isEqualTo(lesionDTO2);
        lesionDTO2.setId(2L);
        assertThat(lesionDTO1).isNotEqualTo(lesionDTO2);
        lesionDTO1.setId(null);
        assertThat(lesionDTO1).isNotEqualTo(lesionDTO2);
    }
}
