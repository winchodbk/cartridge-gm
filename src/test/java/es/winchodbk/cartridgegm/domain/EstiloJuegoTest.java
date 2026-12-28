package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.EstiloJuegoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class EstiloJuegoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(EstiloJuego.class);
        EstiloJuego estiloJuego1 = getEstiloJuegoSample1();
        EstiloJuego estiloJuego2 = new EstiloJuego();
        assertThat(estiloJuego1).isNotEqualTo(estiloJuego2);

        estiloJuego2.setId(estiloJuego1.getId());
        assertThat(estiloJuego1).isEqualTo(estiloJuego2);

        estiloJuego2 = getEstiloJuegoSample2();
        assertThat(estiloJuego1).isNotEqualTo(estiloJuego2);
    }
}
