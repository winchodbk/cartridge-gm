package es.winchodbk.cartridgegm.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A PresetLiga.
 */
@Entity
@Table(name = "preset_liga")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PresetLiga implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "codigo", nullable = false, unique = true)
    private String codigo;

    @NotNull
    @Column(name = "nombre_es", nullable = false)
    private String nombreEs;

    @NotNull
    @Column(name = "nombre_en", nullable = false)
    private String nombreEn;

    @NotNull
    @Min(value = 4)
    @Max(value = 40)
    @Column(name = "num_equipos", nullable = false)
    private Integer numEquipos;

    @NotNull
    @Min(value = 8)
    @Max(value = 18)
    @Column(name = "tamano_plantilla", nullable = false)
    private Integer tamanoPlantilla;

    @NotNull
    @Min(value = 20)
    @Max(value = 500)
    @Column(name = "limite_estrellas", nullable = false)
    private Integer limiteEstrellas;

    @NotNull
    @Min(value = 1)
    @Max(value = 10)
    @Column(name = "rondas_draft", nullable = false)
    private Integer rondasDraft;

    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "rookies_extra")
    private Integer rookiesExtra;

    @Min(value = 5)
    @Max(value = 18)
    @Column(name = "min_jugadores_plantilla")
    private Integer minJugadoresPlantilla;

    @Min(value = 1)
    @Max(value = 10)
    @Column(name = "max_anos_contrato")
    private Integer maxAnosContrato;

    @Min(value = 1)
    @Max(value = 30)
    @Column(name = "dias_mercado")
    private Integer diasMercado;

    @Size(max = 50)
    @Column(name = "nombre_copa_es", length = 50)
    private String nombreCopaEs;

    @Size(max = 50)
    @Column(name = "nombre_copa_en", length = 50)
    private String nombreCopaEn;

    @Min(value = 2)
    @Max(value = 4)
    @Column(name = "plazas_copa")
    private Integer plazasCopa;

    @Min(value = 2)
    @Max(value = 8)
    @Column(name = "plazas_playoffs")
    private Integer plazasPlayoffs;

    @Min(value = 1)
    @Max(value = 7)
    @Column(name = "mejor_de_playoffs")
    private Integer mejorDePlayoffs;

    @Min(value = -20)
    @Max(value = 20)
    @Column(name = "ajuste_nivel_jugadores")
    private Integer ajusteNivelJugadores;

    @Min(value = -20)
    @Max(value = 20)
    @Column(name = "ajuste_nivel_rookies")
    private Integer ajusteNivelRookies;

    @Min(value = 50)
    @Max(value = 90)
    @Column(name = "media_primera_estrella")
    private Integer mediaPrimeraEstrella;

    @Min(value = 1)
    @Max(value = 15)
    @Column(name = "media_por_estrella")
    private Integer mediaPorEstrella;

    @Min(value = 18)
    @Max(value = 40)
    @Column(name = "edad_fin_progresion")
    private Integer edadFinProgresion;

    @Min(value = 20)
    @Max(value = 45)
    @Column(name = "edad_inicio_declive")
    private Integer edadInicioDeclive;

    @Min(value = 25)
    @Max(value = 50)
    @Column(name = "edad_min_retiro")
    private Integer edadMinRetiro;

    @DecimalMin(value = "0")
    @DecimalMax(value = "5")
    @Column(name = "factor_retiro")
    private Double factorRetiro;

    @DecimalMin(value = "1")
    @DecimalMax(value = "6")
    @Column(name = "exponente_anotacion")
    private Double exponenteAnotacion;

    @Column(name = "es_defecto")
    private Boolean esDefecto;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public PresetLiga id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public PresetLiga codigo(String codigo) {
        this.setCodigo(codigo);
        return this;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreEs() {
        return this.nombreEs;
    }

    public PresetLiga nombreEs(String nombreEs) {
        this.setNombreEs(nombreEs);
        return this;
    }

    public void setNombreEs(String nombreEs) {
        this.nombreEs = nombreEs;
    }

    public String getNombreEn() {
        return this.nombreEn;
    }

    public PresetLiga nombreEn(String nombreEn) {
        this.setNombreEn(nombreEn);
        return this;
    }

    public void setNombreEn(String nombreEn) {
        this.nombreEn = nombreEn;
    }

    public Integer getNumEquipos() {
        return this.numEquipos;
    }

    public PresetLiga numEquipos(Integer numEquipos) {
        this.setNumEquipos(numEquipos);
        return this;
    }

    public void setNumEquipos(Integer numEquipos) {
        this.numEquipos = numEquipos;
    }

    public Integer getTamanoPlantilla() {
        return this.tamanoPlantilla;
    }

    public PresetLiga tamanoPlantilla(Integer tamanoPlantilla) {
        this.setTamanoPlantilla(tamanoPlantilla);
        return this;
    }

    public void setTamanoPlantilla(Integer tamanoPlantilla) {
        this.tamanoPlantilla = tamanoPlantilla;
    }

    public Integer getLimiteEstrellas() {
        return this.limiteEstrellas;
    }

    public PresetLiga limiteEstrellas(Integer limiteEstrellas) {
        this.setLimiteEstrellas(limiteEstrellas);
        return this;
    }

    public void setLimiteEstrellas(Integer limiteEstrellas) {
        this.limiteEstrellas = limiteEstrellas;
    }

    public Integer getRondasDraft() {
        return this.rondasDraft;
    }

    public PresetLiga rondasDraft(Integer rondasDraft) {
        this.setRondasDraft(rondasDraft);
        return this;
    }

    public void setRondasDraft(Integer rondasDraft) {
        this.rondasDraft = rondasDraft;
    }

    public Integer getRookiesExtra() {
        return this.rookiesExtra;
    }

    public PresetLiga rookiesExtra(Integer rookiesExtra) {
        this.setRookiesExtra(rookiesExtra);
        return this;
    }

    public void setRookiesExtra(Integer rookiesExtra) {
        this.rookiesExtra = rookiesExtra;
    }

    public Integer getMinJugadoresPlantilla() {
        return this.minJugadoresPlantilla;
    }

    public PresetLiga minJugadoresPlantilla(Integer minJugadoresPlantilla) {
        this.setMinJugadoresPlantilla(minJugadoresPlantilla);
        return this;
    }

    public void setMinJugadoresPlantilla(Integer minJugadoresPlantilla) {
        this.minJugadoresPlantilla = minJugadoresPlantilla;
    }

    public Integer getMaxAnosContrato() {
        return this.maxAnosContrato;
    }

    public PresetLiga maxAnosContrato(Integer maxAnosContrato) {
        this.setMaxAnosContrato(maxAnosContrato);
        return this;
    }

    public void setMaxAnosContrato(Integer maxAnosContrato) {
        this.maxAnosContrato = maxAnosContrato;
    }

    public Integer getDiasMercado() {
        return this.diasMercado;
    }

    public PresetLiga diasMercado(Integer diasMercado) {
        this.setDiasMercado(diasMercado);
        return this;
    }

    public void setDiasMercado(Integer diasMercado) {
        this.diasMercado = diasMercado;
    }

    public String getNombreCopaEs() {
        return this.nombreCopaEs;
    }

    public PresetLiga nombreCopaEs(String nombreCopaEs) {
        this.setNombreCopaEs(nombreCopaEs);
        return this;
    }

    public void setNombreCopaEs(String nombreCopaEs) {
        this.nombreCopaEs = nombreCopaEs;
    }

    public String getNombreCopaEn() {
        return this.nombreCopaEn;
    }

    public PresetLiga nombreCopaEn(String nombreCopaEn) {
        this.setNombreCopaEn(nombreCopaEn);
        return this;
    }

    public void setNombreCopaEn(String nombreCopaEn) {
        this.nombreCopaEn = nombreCopaEn;
    }

    public Integer getPlazasCopa() {
        return this.plazasCopa;
    }

    public PresetLiga plazasCopa(Integer plazasCopa) {
        this.setPlazasCopa(plazasCopa);
        return this;
    }

    public void setPlazasCopa(Integer plazasCopa) {
        this.plazasCopa = plazasCopa;
    }

    public Integer getPlazasPlayoffs() {
        return this.plazasPlayoffs;
    }

    public PresetLiga plazasPlayoffs(Integer plazasPlayoffs) {
        this.setPlazasPlayoffs(plazasPlayoffs);
        return this;
    }

    public void setPlazasPlayoffs(Integer plazasPlayoffs) {
        this.plazasPlayoffs = plazasPlayoffs;
    }

    public Integer getMejorDePlayoffs() {
        return this.mejorDePlayoffs;
    }

    public PresetLiga mejorDePlayoffs(Integer mejorDePlayoffs) {
        this.setMejorDePlayoffs(mejorDePlayoffs);
        return this;
    }

    public void setMejorDePlayoffs(Integer mejorDePlayoffs) {
        this.mejorDePlayoffs = mejorDePlayoffs;
    }

    public Integer getAjusteNivelJugadores() {
        return this.ajusteNivelJugadores;
    }

    public PresetLiga ajusteNivelJugadores(Integer ajusteNivelJugadores) {
        this.setAjusteNivelJugadores(ajusteNivelJugadores);
        return this;
    }

    public void setAjusteNivelJugadores(Integer ajusteNivelJugadores) {
        this.ajusteNivelJugadores = ajusteNivelJugadores;
    }

    public Integer getAjusteNivelRookies() {
        return this.ajusteNivelRookies;
    }

    public PresetLiga ajusteNivelRookies(Integer ajusteNivelRookies) {
        this.setAjusteNivelRookies(ajusteNivelRookies);
        return this;
    }

    public void setAjusteNivelRookies(Integer ajusteNivelRookies) {
        this.ajusteNivelRookies = ajusteNivelRookies;
    }

    public Integer getMediaPrimeraEstrella() {
        return this.mediaPrimeraEstrella;
    }

    public PresetLiga mediaPrimeraEstrella(Integer mediaPrimeraEstrella) {
        this.setMediaPrimeraEstrella(mediaPrimeraEstrella);
        return this;
    }

    public void setMediaPrimeraEstrella(Integer mediaPrimeraEstrella) {
        this.mediaPrimeraEstrella = mediaPrimeraEstrella;
    }

    public Integer getMediaPorEstrella() {
        return this.mediaPorEstrella;
    }

    public PresetLiga mediaPorEstrella(Integer mediaPorEstrella) {
        this.setMediaPorEstrella(mediaPorEstrella);
        return this;
    }

    public void setMediaPorEstrella(Integer mediaPorEstrella) {
        this.mediaPorEstrella = mediaPorEstrella;
    }

    public Integer getEdadFinProgresion() {
        return this.edadFinProgresion;
    }

    public PresetLiga edadFinProgresion(Integer edadFinProgresion) {
        this.setEdadFinProgresion(edadFinProgresion);
        return this;
    }

    public void setEdadFinProgresion(Integer edadFinProgresion) {
        this.edadFinProgresion = edadFinProgresion;
    }

    public Integer getEdadInicioDeclive() {
        return this.edadInicioDeclive;
    }

    public PresetLiga edadInicioDeclive(Integer edadInicioDeclive) {
        this.setEdadInicioDeclive(edadInicioDeclive);
        return this;
    }

    public void setEdadInicioDeclive(Integer edadInicioDeclive) {
        this.edadInicioDeclive = edadInicioDeclive;
    }

    public Integer getEdadMinRetiro() {
        return this.edadMinRetiro;
    }

    public PresetLiga edadMinRetiro(Integer edadMinRetiro) {
        this.setEdadMinRetiro(edadMinRetiro);
        return this;
    }

    public void setEdadMinRetiro(Integer edadMinRetiro) {
        this.edadMinRetiro = edadMinRetiro;
    }

    public Double getFactorRetiro() {
        return this.factorRetiro;
    }

    public PresetLiga factorRetiro(Double factorRetiro) {
        this.setFactorRetiro(factorRetiro);
        return this;
    }

    public void setFactorRetiro(Double factorRetiro) {
        this.factorRetiro = factorRetiro;
    }

    public Double getExponenteAnotacion() {
        return this.exponenteAnotacion;
    }

    public PresetLiga exponenteAnotacion(Double exponenteAnotacion) {
        this.setExponenteAnotacion(exponenteAnotacion);
        return this;
    }

    public void setExponenteAnotacion(Double exponenteAnotacion) {
        this.exponenteAnotacion = exponenteAnotacion;
    }

    public Boolean getEsDefecto() {
        return this.esDefecto;
    }

    public PresetLiga esDefecto(Boolean esDefecto) {
        this.setEsDefecto(esDefecto);
        return this;
    }

    public void setEsDefecto(Boolean esDefecto) {
        this.esDefecto = esDefecto;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PresetLiga)) {
            return false;
        }
        return getId() != null && getId().equals(((PresetLiga) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PresetLiga{" +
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
