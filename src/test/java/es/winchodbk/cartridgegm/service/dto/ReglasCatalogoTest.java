package es.winchodbk.cartridgegm.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Reglas que relacionan varios campos y que JHipster no sabe expresar en el JDL. */
class ReglasCatalogoTest {

    private final Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

    private List<String> errores(Object dto) {
        return validator.validate(dto).stream().map(ConstraintViolation::getMessage).toList();
    }

    private PresetLigaDTO preset() {
        PresetLigaDTO dto = new PresetLigaDTO();
        dto.setCodigo("NBA");
        dto.setNombreEs("Liga");
        dto.setNombreEn("League");
        dto.setNumEquipos(30);
        dto.setTamanoPlantilla(12);
        dto.setLimiteEstrellas(25);
        dto.setRondasDraft(2);
        return dto;
    }

    @Test
    void lasReglasNuevasSonOpcionales() {
        assertThat(errores(preset())).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(ints = { 1, 3, 5, 7 })
    void aceptaEliminatoriasImpares(int partidos) {
        PresetLigaDTO dto = preset();
        dto.setMejorDePlayoffs(partidos);
        assertThat(errores(dto)).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(ints = { 2, 4, 6 })
    void rechazaEliminatoriasPares(int partidos) {
        PresetLigaDTO dto = preset();
        dto.setMejorDePlayoffs(partidos);
        assertThat(errores(dto)).containsExactly("mejorDeImpar");
    }

    @Test
    void rechazaPlazasQueNoCompletanUnCuadro() {
        PresetLigaDTO dto = preset();
        dto.setPlazasPlayoffs(6);
        assertThat(errores(dto)).containsExactly("plazasPotenciaDeDos");
    }

    @Test
    void rechazaUnMinimoMayorQueLaPlantilla() {
        PresetLigaDTO dto = preset();
        dto.setMinJugadoresPlantilla(13);
        assertThat(errores(dto)).containsExactly("minimoMayorQuePlantilla");
    }

    @Test
    void rechazaDeclivesAnterioresAlFinDeLaProgresion() {
        PresetLigaDTO dto = preset();
        dto.setEdadFinProgresion(32);
        dto.setEdadInicioDeclive(31);
        assertThat(errores(dto)).containsExactly("edadesDesordenadas");
    }

    @Test
    void rechazaLesionesConLaDuracionAlReves() {
        LesionDTO dto = new LesionDTO();
        dto.setCodigo("X");
        dto.setNombreEs("X");
        dto.setNombreEn("X");
        dto.setProbabilidad(0.02);
        dto.setDuracionMinJornadas(5);
        dto.setDuracionMaxJornadas(2);
        dto.setPenalizacionRating(3);
        assertThat(errores(dto)).containsExactly("duracionDesordenada");
    }

    @Test
    void rechazaEstilosConTodosLosPesosACero() {
        EstiloJuegoDTO dto = new EstiloJuegoDTO();
        dto.setCodigo("X");
        dto.setNombreEs("X");
        dto.setNombreEn("X");
        dto.setDescripcionEs("X");
        dto.setDescripcionEn("X");
        dto.setRitmo(1.0);
        dto.setMultiplicadorDefensa(1.0);
        dto.setPesoAtaqueTiroExt(0);
        dto.setPesoAtaqueTiroInt(0);
        dto.setPesoAtaquePase(0);
        dto.setPesoAtaqueRebote(0);
        dto.setPesoPuntosTiroExt(50);
        dto.setPesoPuntosTiroInt(50);
        assertThat(errores(dto)).containsExactly("pesosACero");
    }
}
