package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.ArquetipoJugadorTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ArquetipoJugadorTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ArquetipoJugador.class);
        ArquetipoJugador arquetipoJugador1 = getArquetipoJugadorSample1();
        ArquetipoJugador arquetipoJugador2 = new ArquetipoJugador();
        assertThat(arquetipoJugador1).isNotEqualTo(arquetipoJugador2);

        arquetipoJugador2.setId(arquetipoJugador1.getId());
        assertThat(arquetipoJugador1).isEqualTo(arquetipoJugador2);

        arquetipoJugador2 = getArquetipoJugadorSample2();
        assertThat(arquetipoJugador1).isNotEqualTo(arquetipoJugador2);
    }
}
