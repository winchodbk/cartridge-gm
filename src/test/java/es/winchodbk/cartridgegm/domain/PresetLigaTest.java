package es.winchodbk.cartridgegm.domain;

import static es.winchodbk.cartridgegm.domain.PresetLigaTestSamples.*;
import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PresetLigaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(PresetLiga.class);
        PresetLiga presetLiga1 = getPresetLigaSample1();
        PresetLiga presetLiga2 = new PresetLiga();
        assertThat(presetLiga1).isNotEqualTo(presetLiga2);

        presetLiga2.setId(presetLiga1.getId());
        assertThat(presetLiga1).isEqualTo(presetLiga2);

        presetLiga2 = getPresetLigaSample2();
        assertThat(presetLiga1).isNotEqualTo(presetLiga2);
    }
}
