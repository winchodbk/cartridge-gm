package es.winchodbk.cartridgegm.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link es.winchodbk.cartridgegm.domain.PresetLiga} entity. This class is used
 * in {@link es.winchodbk.cartridgegm.web.rest.PresetLigaResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /preset-ligas?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PresetLigaCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigo;

    private StringFilter nombreEs;

    private StringFilter nombreEn;

    private IntegerFilter numEquipos;

    private IntegerFilter tamanoPlantilla;

    private IntegerFilter limiteEstrellas;

    private IntegerFilter rondasDraft;

    private IntegerFilter rookiesExtra;

    private IntegerFilter minJugadoresPlantilla;

    private IntegerFilter maxAnosContrato;

    private IntegerFilter diasMercado;

    private StringFilter nombreCopaEs;

    private StringFilter nombreCopaEn;

    private IntegerFilter plazasCopa;

    private IntegerFilter plazasPlayoffs;

    private IntegerFilter mejorDePlayoffs;

    private IntegerFilter ajusteNivelJugadores;

    private IntegerFilter ajusteNivelRookies;

    private IntegerFilter mediaPrimeraEstrella;

    private IntegerFilter mediaPorEstrella;

    private IntegerFilter edadFinProgresion;

    private IntegerFilter edadInicioDeclive;

    private IntegerFilter edadMinRetiro;

    private DoubleFilter factorRetiro;

    private DoubleFilter exponenteAnotacion;

    private BooleanFilter esDefecto;

    private Boolean distinct;

    public PresetLigaCriteria() {}

    public PresetLigaCriteria(PresetLigaCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.codigo = other.codigo == null ? null : other.codigo.copy();
        this.nombreEs = other.nombreEs == null ? null : other.nombreEs.copy();
        this.nombreEn = other.nombreEn == null ? null : other.nombreEn.copy();
        this.numEquipos = other.numEquipos == null ? null : other.numEquipos.copy();
        this.tamanoPlantilla = other.tamanoPlantilla == null ? null : other.tamanoPlantilla.copy();
        this.limiteEstrellas = other.limiteEstrellas == null ? null : other.limiteEstrellas.copy();
        this.rondasDraft = other.rondasDraft == null ? null : other.rondasDraft.copy();
        this.rookiesExtra = other.rookiesExtra == null ? null : other.rookiesExtra.copy();
        this.minJugadoresPlantilla = other.minJugadoresPlantilla == null ? null : other.minJugadoresPlantilla.copy();
        this.maxAnosContrato = other.maxAnosContrato == null ? null : other.maxAnosContrato.copy();
        this.diasMercado = other.diasMercado == null ? null : other.diasMercado.copy();
        this.nombreCopaEs = other.nombreCopaEs == null ? null : other.nombreCopaEs.copy();
        this.nombreCopaEn = other.nombreCopaEn == null ? null : other.nombreCopaEn.copy();
        this.plazasCopa = other.plazasCopa == null ? null : other.plazasCopa.copy();
        this.plazasPlayoffs = other.plazasPlayoffs == null ? null : other.plazasPlayoffs.copy();
        this.mejorDePlayoffs = other.mejorDePlayoffs == null ? null : other.mejorDePlayoffs.copy();
        this.ajusteNivelJugadores = other.ajusteNivelJugadores == null ? null : other.ajusteNivelJugadores.copy();
        this.ajusteNivelRookies = other.ajusteNivelRookies == null ? null : other.ajusteNivelRookies.copy();
        this.mediaPrimeraEstrella = other.mediaPrimeraEstrella == null ? null : other.mediaPrimeraEstrella.copy();
        this.mediaPorEstrella = other.mediaPorEstrella == null ? null : other.mediaPorEstrella.copy();
        this.edadFinProgresion = other.edadFinProgresion == null ? null : other.edadFinProgresion.copy();
        this.edadInicioDeclive = other.edadInicioDeclive == null ? null : other.edadInicioDeclive.copy();
        this.edadMinRetiro = other.edadMinRetiro == null ? null : other.edadMinRetiro.copy();
        this.factorRetiro = other.factorRetiro == null ? null : other.factorRetiro.copy();
        this.exponenteAnotacion = other.exponenteAnotacion == null ? null : other.exponenteAnotacion.copy();
        this.esDefecto = other.esDefecto == null ? null : other.esDefecto.copy();
        this.distinct = other.distinct;
    }

    @Override
    public PresetLigaCriteria copy() {
        return new PresetLigaCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public LongFilter id() {
        if (id == null) {
            id = new LongFilter();
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getCodigo() {
        return codigo;
    }

    public StringFilter codigo() {
        if (codigo == null) {
            codigo = new StringFilter();
        }
        return codigo;
    }

    public void setCodigo(StringFilter codigo) {
        this.codigo = codigo;
    }

    public StringFilter getNombreEs() {
        return nombreEs;
    }

    public StringFilter nombreEs() {
        if (nombreEs == null) {
            nombreEs = new StringFilter();
        }
        return nombreEs;
    }

    public void setNombreEs(StringFilter nombreEs) {
        this.nombreEs = nombreEs;
    }

    public StringFilter getNombreEn() {
        return nombreEn;
    }

    public StringFilter nombreEn() {
        if (nombreEn == null) {
            nombreEn = new StringFilter();
        }
        return nombreEn;
    }

    public void setNombreEn(StringFilter nombreEn) {
        this.nombreEn = nombreEn;
    }

    public IntegerFilter getNumEquipos() {
        return numEquipos;
    }

    public IntegerFilter numEquipos() {
        if (numEquipos == null) {
            numEquipos = new IntegerFilter();
        }
        return numEquipos;
    }

    public void setNumEquipos(IntegerFilter numEquipos) {
        this.numEquipos = numEquipos;
    }

    public IntegerFilter getTamanoPlantilla() {
        return tamanoPlantilla;
    }

    public IntegerFilter tamanoPlantilla() {
        if (tamanoPlantilla == null) {
            tamanoPlantilla = new IntegerFilter();
        }
        return tamanoPlantilla;
    }

    public void setTamanoPlantilla(IntegerFilter tamanoPlantilla) {
        this.tamanoPlantilla = tamanoPlantilla;
    }

    public IntegerFilter getLimiteEstrellas() {
        return limiteEstrellas;
    }

    public IntegerFilter limiteEstrellas() {
        if (limiteEstrellas == null) {
            limiteEstrellas = new IntegerFilter();
        }
        return limiteEstrellas;
    }

    public void setLimiteEstrellas(IntegerFilter limiteEstrellas) {
        this.limiteEstrellas = limiteEstrellas;
    }

    public IntegerFilter getRondasDraft() {
        return rondasDraft;
    }

    public IntegerFilter rondasDraft() {
        if (rondasDraft == null) {
            rondasDraft = new IntegerFilter();
        }
        return rondasDraft;
    }

    public void setRondasDraft(IntegerFilter rondasDraft) {
        this.rondasDraft = rondasDraft;
    }

    public IntegerFilter getRookiesExtra() {
        return rookiesExtra;
    }

    public IntegerFilter rookiesExtra() {
        if (rookiesExtra == null) {
            rookiesExtra = new IntegerFilter();
        }
        return rookiesExtra;
    }

    public void setRookiesExtra(IntegerFilter rookiesExtra) {
        this.rookiesExtra = rookiesExtra;
    }

    public IntegerFilter getMinJugadoresPlantilla() {
        return minJugadoresPlantilla;
    }

    public IntegerFilter minJugadoresPlantilla() {
        if (minJugadoresPlantilla == null) {
            minJugadoresPlantilla = new IntegerFilter();
        }
        return minJugadoresPlantilla;
    }

    public void setMinJugadoresPlantilla(IntegerFilter minJugadoresPlantilla) {
        this.minJugadoresPlantilla = minJugadoresPlantilla;
    }

    public IntegerFilter getMaxAnosContrato() {
        return maxAnosContrato;
    }

    public IntegerFilter maxAnosContrato() {
        if (maxAnosContrato == null) {
            maxAnosContrato = new IntegerFilter();
        }
        return maxAnosContrato;
    }

    public void setMaxAnosContrato(IntegerFilter maxAnosContrato) {
        this.maxAnosContrato = maxAnosContrato;
    }

    public IntegerFilter getDiasMercado() {
        return diasMercado;
    }

    public IntegerFilter diasMercado() {
        if (diasMercado == null) {
            diasMercado = new IntegerFilter();
        }
        return diasMercado;
    }

    public void setDiasMercado(IntegerFilter diasMercado) {
        this.diasMercado = diasMercado;
    }

    public StringFilter getNombreCopaEs() {
        return nombreCopaEs;
    }

    public StringFilter nombreCopaEs() {
        if (nombreCopaEs == null) {
            nombreCopaEs = new StringFilter();
        }
        return nombreCopaEs;
    }

    public void setNombreCopaEs(StringFilter nombreCopaEs) {
        this.nombreCopaEs = nombreCopaEs;
    }

    public StringFilter getNombreCopaEn() {
        return nombreCopaEn;
    }

    public StringFilter nombreCopaEn() {
        if (nombreCopaEn == null) {
            nombreCopaEn = new StringFilter();
        }
        return nombreCopaEn;
    }

    public void setNombreCopaEn(StringFilter nombreCopaEn) {
        this.nombreCopaEn = nombreCopaEn;
    }

    public IntegerFilter getPlazasCopa() {
        return plazasCopa;
    }

    public IntegerFilter plazasCopa() {
        if (plazasCopa == null) {
            plazasCopa = new IntegerFilter();
        }
        return plazasCopa;
    }

    public void setPlazasCopa(IntegerFilter plazasCopa) {
        this.plazasCopa = plazasCopa;
    }

    public IntegerFilter getPlazasPlayoffs() {
        return plazasPlayoffs;
    }

    public IntegerFilter plazasPlayoffs() {
        if (plazasPlayoffs == null) {
            plazasPlayoffs = new IntegerFilter();
        }
        return plazasPlayoffs;
    }

    public void setPlazasPlayoffs(IntegerFilter plazasPlayoffs) {
        this.plazasPlayoffs = plazasPlayoffs;
    }

    public IntegerFilter getMejorDePlayoffs() {
        return mejorDePlayoffs;
    }

    public IntegerFilter mejorDePlayoffs() {
        if (mejorDePlayoffs == null) {
            mejorDePlayoffs = new IntegerFilter();
        }
        return mejorDePlayoffs;
    }

    public void setMejorDePlayoffs(IntegerFilter mejorDePlayoffs) {
        this.mejorDePlayoffs = mejorDePlayoffs;
    }

    public IntegerFilter getAjusteNivelJugadores() {
        return ajusteNivelJugadores;
    }

    public IntegerFilter ajusteNivelJugadores() {
        if (ajusteNivelJugadores == null) {
            ajusteNivelJugadores = new IntegerFilter();
        }
        return ajusteNivelJugadores;
    }

    public void setAjusteNivelJugadores(IntegerFilter ajusteNivelJugadores) {
        this.ajusteNivelJugadores = ajusteNivelJugadores;
    }

    public IntegerFilter getAjusteNivelRookies() {
        return ajusteNivelRookies;
    }

    public IntegerFilter ajusteNivelRookies() {
        if (ajusteNivelRookies == null) {
            ajusteNivelRookies = new IntegerFilter();
        }
        return ajusteNivelRookies;
    }

    public void setAjusteNivelRookies(IntegerFilter ajusteNivelRookies) {
        this.ajusteNivelRookies = ajusteNivelRookies;
    }

    public IntegerFilter getMediaPrimeraEstrella() {
        return mediaPrimeraEstrella;
    }

    public IntegerFilter mediaPrimeraEstrella() {
        if (mediaPrimeraEstrella == null) {
            mediaPrimeraEstrella = new IntegerFilter();
        }
        return mediaPrimeraEstrella;
    }

    public void setMediaPrimeraEstrella(IntegerFilter mediaPrimeraEstrella) {
        this.mediaPrimeraEstrella = mediaPrimeraEstrella;
    }

    public IntegerFilter getMediaPorEstrella() {
        return mediaPorEstrella;
    }

    public IntegerFilter mediaPorEstrella() {
        if (mediaPorEstrella == null) {
            mediaPorEstrella = new IntegerFilter();
        }
        return mediaPorEstrella;
    }

    public void setMediaPorEstrella(IntegerFilter mediaPorEstrella) {
        this.mediaPorEstrella = mediaPorEstrella;
    }

    public IntegerFilter getEdadFinProgresion() {
        return edadFinProgresion;
    }

    public IntegerFilter edadFinProgresion() {
        if (edadFinProgresion == null) {
            edadFinProgresion = new IntegerFilter();
        }
        return edadFinProgresion;
    }

    public void setEdadFinProgresion(IntegerFilter edadFinProgresion) {
        this.edadFinProgresion = edadFinProgresion;
    }

    public IntegerFilter getEdadInicioDeclive() {
        return edadInicioDeclive;
    }

    public IntegerFilter edadInicioDeclive() {
        if (edadInicioDeclive == null) {
            edadInicioDeclive = new IntegerFilter();
        }
        return edadInicioDeclive;
    }

    public void setEdadInicioDeclive(IntegerFilter edadInicioDeclive) {
        this.edadInicioDeclive = edadInicioDeclive;
    }

    public IntegerFilter getEdadMinRetiro() {
        return edadMinRetiro;
    }

    public IntegerFilter edadMinRetiro() {
        if (edadMinRetiro == null) {
            edadMinRetiro = new IntegerFilter();
        }
        return edadMinRetiro;
    }

    public void setEdadMinRetiro(IntegerFilter edadMinRetiro) {
        this.edadMinRetiro = edadMinRetiro;
    }

    public DoubleFilter getFactorRetiro() {
        return factorRetiro;
    }

    public DoubleFilter factorRetiro() {
        if (factorRetiro == null) {
            factorRetiro = new DoubleFilter();
        }
        return factorRetiro;
    }

    public void setFactorRetiro(DoubleFilter factorRetiro) {
        this.factorRetiro = factorRetiro;
    }

    public DoubleFilter getExponenteAnotacion() {
        return exponenteAnotacion;
    }

    public DoubleFilter exponenteAnotacion() {
        if (exponenteAnotacion == null) {
            exponenteAnotacion = new DoubleFilter();
        }
        return exponenteAnotacion;
    }

    public void setExponenteAnotacion(DoubleFilter exponenteAnotacion) {
        this.exponenteAnotacion = exponenteAnotacion;
    }

    public BooleanFilter getEsDefecto() {
        return esDefecto;
    }

    public BooleanFilter esDefecto() {
        if (esDefecto == null) {
            esDefecto = new BooleanFilter();
        }
        return esDefecto;
    }

    public void setEsDefecto(BooleanFilter esDefecto) {
        this.esDefecto = esDefecto;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final PresetLigaCriteria that = (PresetLigaCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigo, that.codigo) &&
            Objects.equals(nombreEs, that.nombreEs) &&
            Objects.equals(nombreEn, that.nombreEn) &&
            Objects.equals(numEquipos, that.numEquipos) &&
            Objects.equals(tamanoPlantilla, that.tamanoPlantilla) &&
            Objects.equals(limiteEstrellas, that.limiteEstrellas) &&
            Objects.equals(rondasDraft, that.rondasDraft) &&
            Objects.equals(rookiesExtra, that.rookiesExtra) &&
            Objects.equals(minJugadoresPlantilla, that.minJugadoresPlantilla) &&
            Objects.equals(maxAnosContrato, that.maxAnosContrato) &&
            Objects.equals(diasMercado, that.diasMercado) &&
            Objects.equals(nombreCopaEs, that.nombreCopaEs) &&
            Objects.equals(nombreCopaEn, that.nombreCopaEn) &&
            Objects.equals(plazasCopa, that.plazasCopa) &&
            Objects.equals(plazasPlayoffs, that.plazasPlayoffs) &&
            Objects.equals(mejorDePlayoffs, that.mejorDePlayoffs) &&
            Objects.equals(ajusteNivelJugadores, that.ajusteNivelJugadores) &&
            Objects.equals(ajusteNivelRookies, that.ajusteNivelRookies) &&
            Objects.equals(mediaPrimeraEstrella, that.mediaPrimeraEstrella) &&
            Objects.equals(mediaPorEstrella, that.mediaPorEstrella) &&
            Objects.equals(edadFinProgresion, that.edadFinProgresion) &&
            Objects.equals(edadInicioDeclive, that.edadInicioDeclive) &&
            Objects.equals(edadMinRetiro, that.edadMinRetiro) &&
            Objects.equals(factorRetiro, that.factorRetiro) &&
            Objects.equals(exponenteAnotacion, that.exponenteAnotacion) &&
            Objects.equals(esDefecto, that.esDefecto) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigo,
            nombreEs,
            nombreEn,
            numEquipos,
            tamanoPlantilla,
            limiteEstrellas,
            rondasDraft,
            rookiesExtra,
            minJugadoresPlantilla,
            maxAnosContrato,
            diasMercado,
            nombreCopaEs,
            nombreCopaEn,
            plazasCopa,
            plazasPlayoffs,
            mejorDePlayoffs,
            ajusteNivelJugadores,
            ajusteNivelRookies,
            mediaPrimeraEstrella,
            mediaPorEstrella,
            edadFinProgresion,
            edadInicioDeclive,
            edadMinRetiro,
            factorRetiro,
            exponenteAnotacion,
            esDefecto,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PresetLigaCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (codigo != null ? "codigo=" + codigo + ", " : "") +
            (nombreEs != null ? "nombreEs=" + nombreEs + ", " : "") +
            (nombreEn != null ? "nombreEn=" + nombreEn + ", " : "") +
            (numEquipos != null ? "numEquipos=" + numEquipos + ", " : "") +
            (tamanoPlantilla != null ? "tamanoPlantilla=" + tamanoPlantilla + ", " : "") +
            (limiteEstrellas != null ? "limiteEstrellas=" + limiteEstrellas + ", " : "") +
            (rondasDraft != null ? "rondasDraft=" + rondasDraft + ", " : "") +
            (rookiesExtra != null ? "rookiesExtra=" + rookiesExtra + ", " : "") +
            (minJugadoresPlantilla != null ? "minJugadoresPlantilla=" + minJugadoresPlantilla + ", " : "") +
            (maxAnosContrato != null ? "maxAnosContrato=" + maxAnosContrato + ", " : "") +
            (diasMercado != null ? "diasMercado=" + diasMercado + ", " : "") +
            (nombreCopaEs != null ? "nombreCopaEs=" + nombreCopaEs + ", " : "") +
            (nombreCopaEn != null ? "nombreCopaEn=" + nombreCopaEn + ", " : "") +
            (plazasCopa != null ? "plazasCopa=" + plazasCopa + ", " : "") +
            (plazasPlayoffs != null ? "plazasPlayoffs=" + plazasPlayoffs + ", " : "") +
            (mejorDePlayoffs != null ? "mejorDePlayoffs=" + mejorDePlayoffs + ", " : "") +
            (ajusteNivelJugadores != null ? "ajusteNivelJugadores=" + ajusteNivelJugadores + ", " : "") +
            (ajusteNivelRookies != null ? "ajusteNivelRookies=" + ajusteNivelRookies + ", " : "") +
            (mediaPrimeraEstrella != null ? "mediaPrimeraEstrella=" + mediaPrimeraEstrella + ", " : "") +
            (mediaPorEstrella != null ? "mediaPorEstrella=" + mediaPorEstrella + ", " : "") +
            (edadFinProgresion != null ? "edadFinProgresion=" + edadFinProgresion + ", " : "") +
            (edadInicioDeclive != null ? "edadInicioDeclive=" + edadInicioDeclive + ", " : "") +
            (edadMinRetiro != null ? "edadMinRetiro=" + edadMinRetiro + ", " : "") +
            (factorRetiro != null ? "factorRetiro=" + factorRetiro + ", " : "") +
            (exponenteAnotacion != null ? "exponenteAnotacion=" + exponenteAnotacion + ", " : "") +
            (esDefecto != null ? "esDefecto=" + esDefecto + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
