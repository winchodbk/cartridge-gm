package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ApodoEquipoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ApodoEquipoDTO.class);
        ApodoEquipoDTO apodoEquipoDTO1 = new ApodoEquipoDTO();
        apodoEquipoDTO1.setId(1L);
        ApodoEquipoDTO apodoEquipoDTO2 = new ApodoEquipoDTO();
        assertThat(apodoEquipoDTO1).isNotEqualTo(apodoEquipoDTO2);
        apodoEquipoDTO2.setId(apodoEquipoDTO1.getId());
        assertThat(apodoEquipoDTO1).isEqualTo(apodoEquipoDTO2);
        apodoEquipoDTO2.setId(2L);
        assertThat(apodoEquipoDTO1).isNotEqualTo(apodoEquipoDTO2);
        apodoEquipoDTO1.setId(null);
        assertThat(apodoEquipoDTO1).isNotEqualTo(apodoEquipoDTO2);
    }
}
