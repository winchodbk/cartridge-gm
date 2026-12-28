package es.winchodbk.cartridgegm.service.criteria;

import es.winchodbk.cartridgegm.domain.enumeration.Conferencia;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link es.winchodbk.cartridgegm.domain.Ciudad} entity. This class is used
 * in {@link es.winchodbk.cartridgegm.web.rest.CiudadResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /ciudads?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CiudadCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Conferencia
     */
    public static class ConferenciaFilter extends Filter<Conferencia> {

        public ConferenciaFilter() {}

        public ConferenciaFilter(ConferenciaFilter filter) {
            super(filter);
        }

        @Override
        public ConferenciaFilter copy() {
            return new ConferenciaFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter nombre;

    private StringFilter abreviatura;

    private ConferenciaFilter conferencia;

    private BooleanFilter activa;

    private Boolean distinct;

    public CiudadCriteria() {}

    public CiudadCriteria(CiudadCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.nombre = other.nombre == null ? null : other.nombre.copy();
        this.abreviatura = other.abreviatura == null ? null : other.abreviatura.copy();
        this.conferencia = other.conferencia == null ? null : other.conferencia.copy();
        this.activa = other.activa == null ? null : other.activa.copy();
        this.distinct = other.distinct;
    }

    @Override
    public CiudadCriteria copy() {
        return new CiudadCriteria(this);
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

    public StringFilter getNombre() {
        return nombre;
    }

    public StringFilter nombre() {
        if (nombre == null) {
            nombre = new StringFilter();
        }
        return nombre;
    }

    public void setNombre(StringFilter nombre) {
        this.nombre = nombre;
    }

    public StringFilter getAbreviatura() {
        return abreviatura;
    }

    public StringFilter abreviatura() {
        if (abreviatura == null) {
            abreviatura = new StringFilter();
        }
        return abreviatura;
    }

    public void setAbreviatura(StringFilter abreviatura) {
        this.abreviatura = abreviatura;
    }

    public ConferenciaFilter getConferencia() {
        return conferencia;
    }

    public ConferenciaFilter conferencia() {
        if (conferencia == null) {
            conferencia = new ConferenciaFilter();
        }
        return conferencia;
    }

    public void setConferencia(ConferenciaFilter conferencia) {
        this.conferencia = conferencia;
    }

    public BooleanFilter getActiva() {
        return activa;
    }

    public BooleanFilter activa() {
        if (activa == null) {
            activa = new BooleanFilter();
        }
        return activa;
    }

    public void setActiva(BooleanFilter activa) {
        this.activa = activa;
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
        final CiudadCriteria that = (CiudadCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(nombre, that.nombre) &&
            Objects.equals(abreviatura, that.abreviatura) &&
            Objects.equals(conferencia, that.conferencia) &&
            Objects.equals(activa, that.activa) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre, abreviatura, conferencia, activa, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CiudadCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (nombre != null ? "nombre=" + nombre + ", " : "") +
            (abreviatura != null ? "abreviatura=" + abreviatura + ", " : "") +
            (conferencia != null ? "conferencia=" + conferencia + ", " : "") +
            (activa != null ? "activa=" + activa + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
