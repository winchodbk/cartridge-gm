package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.ApodoEquipoTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class ApodoEquipoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(ApodoEquipo.class);
        ApodoEquipo apodoEquipo1 = getApodoEquipoSample1();
        ApodoEquipo apodoEquipo2 = new ApodoEquipo();
        assertThat(apodoEquipo1).isNotEqualTo(apodoEquipo2);

        apodoEquipo2.setId(apodoEquipo1.getId());
        assertThat(apodoEquipo1).isEqualTo(apodoEquipo2);

        apodoEquipo2 = getApodoEquipoSample2();
        assertThat(apodoEquipo1).isNotEqualTo(apodoEquipo2);
    }
}
