package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.CiudadTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class CiudadTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Ciudad.class);
        Ciudad ciudad1 = getCiudadSample1();
        Ciudad ciudad2 = new Ciudad();
        assertThat(ciudad1).isNotEqualTo(ciudad2);

        ciudad2.setId(ciudad1.getId());
        assertThat(ciudad1).isEqualTo(ciudad2);

        ciudad2 = getCiudadSample2();
        assertThat(ciudad1).isNotEqualTo(ciudad2);
    }
}
