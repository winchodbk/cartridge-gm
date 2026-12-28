package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import es.winchodbk.cartridgegm.web.rest.TestUtil;
import org.junit.jupiter.api.Test;

class PresetLigaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(PresetLigaDTO.class);
        PresetLigaDTO presetLigaDTO1 = new PresetLigaDTO();
        presetLigaDTO1.setId(1L);
        PresetLigaDTO presetLigaDTO2 = new PresetLigaDTO();
        assertThat(presetLigaDTO1).isNotEqualTo(presetLigaDTO2);
        presetLigaDTO2.setId(presetLigaDTO1.getId());
        assertThat(presetLigaDTO1).isEqualTo(presetLigaDTO2);
        presetLigaDTO2.setId(2L);
        assertThat(presetLigaDTO1).isNotEqualTo(presetLigaDTO2);
        presetLigaDTO1.setId(null);
        assertThat(presetLigaDTO1).isNotEqualTo(presetLigaDTO2);
    }
}
