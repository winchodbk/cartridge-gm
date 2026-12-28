package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArquetipoJugadorDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(ArquetipoJugadorDTO.class);
        ArquetipoJugadorDTO arquetipoJugadorDTO1 = new ArquetipoJugadorDTO();
        arquetipoJugadorDTO1.setId(1L);
        ArquetipoJugadorDTO arquetipoJugadorDTO2 = new ArquetipoJugadorDTO();
        assertThat(arquetipoJugadorDTO1).isNotEqualTo(arquetipoJugadorDTO2);
        arquetipoJugadorDTO2.setId(arquetipoJugadorDTO1.getId());
        assertThat(arquetipoJugadorDTO1).isEqualTo(arquetipoJugadorDTO2);
        arquetipoJugadorDTO2.setId(2L);
        assertThat(arquetipoJugadorDTO1).isNotEqualTo(arquetipoJugadorDTO2);
        arquetipoJugadorDTO1.setId(null);
        assertThat(arquetipoJugadorDTO1).isNotEqualTo(arquetipoJugadorDTO2);
    }
}
