package es.winchodbk.cartridgegm.service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link es.winchodbk.cartridgegm.domain.PresetLiga} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PresetLigaDTO implements Serializable {

    private Long id;

    @NotNull
    private String codigo;

    @NotNull
    private String nombreEs;

    @NotNull
    private String nombreEn;

    @NotNull
    @Min(value = 4)
    @Max(value = 40)
    private Integer numEquipos;

    @NotNull
    @Min(value = 8)
    @Max(value = 18)
    private Integer tamanoPlantilla;

    @NotNull
    @Min(value = 20)
    @Max(value = 500)
    private Integer limiteEstrellas;

    @NotNull
    @Min(value = 1)
    @Max(value = 10)
    private Integer rondasDraft;

    @Min(value = 0)
    @Max(value = 100)
    private Integer rookiesExtra;

    @Min(value = 5)
    @Max(value = 18)
    private Integer minJugadoresPlantilla;

    @Min(value = 1)
    @Max(value = 10)
    private Integer maxAnosContrato;

    @Min(value = 1)
    @Max(value = 30)
    private Integer diasMercado;

    @Size(max = 50)
    private String nombreCopaEs;

    @Size(max = 50)
    private String nombreCopaEn;

    @Min(value = 2)
    @Max(value = 4)
    private Integer plazasCopa;

    @Min(value = 2)
    @Max(value = 8)
    private Integer plazasPlayoffs;

    @Min(value = 1)
    @Max(value = 7)
    private Integer mejorDePlayoffs;

    @Min(value = -20)
    @Max(value = 20)
    private Integer ajusteNivelJugadores;

    @Min(value = -20)
    @Max(value = 20)
    private Integer ajusteNivelRookies;

    @Min(value = 50)
    @Max(value = 90)
    private Integer mediaPrimeraEstrella;

    @Min(value = 1)
    @Max(value = 15)
    private Integer mediaPorEstrella;

    @Min(value = 18)
    @Max(value = 40)
    private Integer edadFinProgresion;

    @Min(value = 20)
    @Max(value = 45)
    private Integer edadInicioDeclive;

    @Min(value = 25)
    @Max(value = 50)
    private Integer edadMinRetiro;

    @DecimalMin(value = "0")
    @DecimalMax(value = "5")
    private Double factorRetiro;

    @DecimalMin(value = "1")
    @DecimalMax(value = "6")
    private Double exponenteAnotacion;

    private Boolean esDefecto;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreEs() {
        return nombreEs;
    }

    public void setNombreEs(String nombreEs) {
        this.nombreEs = nombreEs;
    }

    public String getNombreEn() {
        return nombreEn;
    }

    public void setNombreEn(String nombreEn) {
        this.nombreEn = nombreEn;
    }

    public Integer getNumEquipos() {
        return numEquipos;
    }

    public void setNumEquipos(Integer numEquipos) {
        this.numEquipos = numEquipos;
    }

    public Integer getTamanoPlantilla() {
        return tamanoPlantilla;
    }

    public void setTamanoPlantilla(Integer tamanoPlantilla) {
        this.tamanoPlantilla = tamanoPlantilla;
    }

    public Integer getLimiteEstrellas() {
        return limiteEstrellas;
    }

    public void setLimiteEstrellas(Integer limiteEstrellas) {
        this.limiteEstrellas = limiteEstrellas;
    }

    public Integer getRondasDraft() {
        return rondasDraft;
    }

    public void setRondasDraft(Integer rondasDraft) {
        this.rondasDraft = rondasDraft;
    }

    public Integer getRookiesExtra() {
        return rookiesExtra;
    }

    public void setRookiesExtra(Integer rookiesExtra) {
        this.rookiesExtra = rookiesExtra;
    }

    public Integer getMinJugadoresPlantilla() {
        return minJugadoresPlantilla;
    }

    public void setMinJugadoresPlantilla(Integer minJugadoresPlantilla) {
        this.minJugadoresPlantilla = minJugadoresPlantilla;
    }

    public Integer getMaxAnosContrato() {
        return maxAnosContrato;
    }

    public void setMaxAnosContrato(Integer maxAnosContrato) {
        this.maxAnosContrato = maxAnosContrato;
    }

    public Integer getDiasMercado() {
        return diasMercado;
    }

    public void setDiasMercado(Integer diasMercado) {
        this.diasMercado = diasMercado;
    }

    public String getNombreCopaEs() {
        return nombreCopaEs;
    }

    public void setNombreCopaEs(String nombreCopaEs) {
        this.nombreCopaEs = nombreCopaEs;
    }

    public String getNombreCopaEn() {
        return nombreCopaEn;
    }

    public void setNombreCopaEn(String nombreCopaEn) {
        this.nombreCopaEn = nombreCopaEn;
    }

    public Integer getPlazasCopa() {
        return plazasCopa;
    }

    public void setPlazasCopa(Integer plazasCopa) {
        this.plazasCopa = plazasCopa;
    }

    public Integer getPlazasPlayoffs() {
        return plazasPlayoffs;
    }

    public void setPlazasPlayoffs(Integer plazasPlayoffs) {
        this.plazasPlayoffs = plazasPlayoffs;
    }

    public Integer getMejorDePlayoffs() {
        return mejorDePlayoffs;
    }

    public void setMejorDePlayoffs(Integer mejorDePlayoffs) {
        this.mejorDePlayoffs = mejorDePlayoffs;
    }

    public Integer getAjusteNivelJugadores() {
        return ajusteNivelJugadores;
    }

    public void setAjusteNivelJugadores(Integer ajusteNivelJugadores) {
        this.ajusteNivelJugadores = ajusteNivelJugadores;
    }

    public Integer getAjusteNivelRookies() {
        return ajusteNivelRookies;
    }

    public void setAjusteNivelRookies(Integer ajusteNivelRookies) {
        this.ajusteNivelRookies = ajusteNivelRookies;
    }

    public Integer getMediaPrimeraEstrella() {
        return mediaPrimeraEstrella;
    }

    public void setMediaPrimeraEstrella(Integer mediaPrimeraEstrella) {
        this.mediaPrimeraEstrella = mediaPrimeraEstrella;
    }

    public Integer getMediaPorEstrella() {
        return mediaPorEstrella;
    }

    public void setMediaPorEstrella(Integer mediaPorEstrella) {
        this.mediaPorEstrella = mediaPorEstrella;
    }

    public Integer getEdadFinProgresion() {
        return edadFinProgresion;
    }

    public void setEdadFinProgresion(Integer edadFinProgresion) {
        this.edadFinProgresion = edadFinProgresion;
    }

    public Integer getEdadInicioDeclive() {
        return edadInicioDeclive;
    }

    public void setEdadInicioDeclive(Integer edadInicioDeclive) {
        this.edadInicioDeclive = edadInicioDeclive;
    }

    public Integer getEdadMinRetiro() {
        return edadMinRetiro;
    }

    public void setEdadMinRetiro(Integer edadMinRetiro) {
        this.edadMinRetiro = edadMinRetiro;
    }

    public Double getFactorRetiro() {
        return factorRetiro;
    }

    public void setFactorRetiro(Double factorRetiro) {
        this.factorRetiro = factorRetiro;
    }

    public Double getExponenteAnotacion() {
        return exponenteAnotacion;
    }

    public void setExponenteAnotacion(Double exponenteAnotacion) {
        this.exponenteAnotacion = exponenteAnotacion;
    }

    public Boolean getEsDefecto() {
        return esDefecto;
    }

    public void setEsDefecto(Boolean esDefecto) {
        this.esDefecto = esDefecto;
    }

    @JsonIgnore
    @AssertTrue(message = "mejorDeImpar")
    public boolean isMejorDePlayoffsValido() {
        return mejorDePlayoffs == null || mejorDePlayoffs % 2 == 1;
    }

    @JsonIgnore
    @AssertTrue(message = "plazasPotenciaDeDos")
    public boolean isPlazasValidas() {
        return (
            (plazasCopa == null || Integer.bitCount(plazasCopa) == 1) && (plazasPlayoffs == null || Integer.bitCount(plazasPlayoffs) == 1)
        );
    }

    @JsonIgnore
    @AssertTrue(message = "minimoMayorQuePlantilla")
    public boolean isPlantillaValida() {
        return minJugadoresPlantilla == null || tamanoPlantilla == null || minJugadoresPlantilla <= tamanoPlantilla;
    }

    @JsonIgnore
    @AssertTrue(message = "edadesDesordenadas")
    public boolean isEdadesValidas() {
        return edadFinProgresion == null || edadInicioDeclive == null || edadFinProgresion < edadInicioDeclive;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PresetLigaDTO)) {
            return false;
        }

        PresetLigaDTO presetLigaDTO = (PresetLigaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, presetLigaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PresetLigaDTO{" +
            "id=" + getId() +
            ", codigo='" + getCodigo() + "'" +
            ", nombreEs='" + getNombreEs() + "'" +
            ", nombreEn='" + getNombreEn() + "'" +
            ", numEquipos=" + getNumEquipos() +
            ", tamanoPlantilla=" + getTamanoPlantilla() +
            ", limiteEstrellas=" + getLimiteEstrellas() +
            ", rondasDraft=" + getRondasDraft() +
            ", rookiesExtra=" + getRookiesExtra() +
            ", minJugadoresPlantilla=" + getMinJugadoresPlantilla() +
            ", maxAnosContrato=" + getMaxAnosContrato() +
            ", diasMercado=" + getDiasMercado() +
            ", nombreCopaEs='" + getNombreCopaEs() + "'" +
            ", nombreCopaEn='" + getNombreCopaEn() + "'" +
            ", plazasCopa=" + getPlazasCopa() +
            ", plazasPlayoffs=" + getPlazasPlayoffs() +
            ", mejorDePlayoffs=" + getMejorDePlayoffs() +
            ", ajusteNivelJugadores=" + getAjusteNivelJugadores() +
            ", ajusteNivelRookies=" + getAjusteNivelRookies() +
            ", mediaPrimeraEstrella=" + getMediaPrimeraEstrella() +
            ", mediaPorEstrella=" + getMediaPorEstrella() +
            ", edadFinProgresion=" + getEdadFinProgresion() +
            ", edadInicioDeclive=" + getEdadInicioDeclive() +
            ", edadMinRetiro=" + getEdadMinRetiro() +
            ", factorRetiro=" + getFactorRetiro() +
            ", exponenteAnotacion=" + getExponenteAnotacion() +
            ", esDefecto='" + getEsDefecto() + "'" +
            "}";
    }
}
