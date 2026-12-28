package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.NombreTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class NombreTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Nombre.class);
        Nombre nombre1 = getNombreSample1();
        Nombre nombre2 = new Nombre();
        assertThat(nombre1).isNotEqualTo(nombre2);

        nombre2.setId(nombre1.getId());
        assertThat(nombre1).isEqualTo(nombre2);

        nombre2 = getNombreSample2();
        assertThat(nombre1).isNotEqualTo(nombre2);
    }
}
