package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.ApellidoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ApellidoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Apellido.class);
        Apellido apellido1 = getApellidoSample1();
        Apellido apellido2 = new Apellido();
        assertThat(apellido1).isNotEqualTo(apellido2);

        apellido2.setId(apellido1.getId());
        assertThat(apellido1).isEqualTo(apellido2);

        apellido2 = getApellidoSample2();
        assertThat(apellido1).isNotEqualTo(apellido2);
    }
}
