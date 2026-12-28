package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.LesionTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class LesionTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Lesion.class);
        Lesion lesion1 = getLesionSample1();
        Lesion lesion2 = new Lesion();
        assertThat(lesion1).isNotEqualTo(lesion2);

        lesion2.setId(lesion1.getId());
        assertThat(lesion1).isEqualTo(lesion2);

        lesion2 = getLesionSample2();
        assertThat(lesion1).isNotEqualTo(lesion2);
    }
}
