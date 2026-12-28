package es.winchodbk.cartridgegm.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link es.winchodbk.cartridgegm.domain.Apellido} entity. This class is used
 * in {@link es.winchodbk.cartridgegm.web.rest.ApellidoResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /apellidos?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ApellidoCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter valor;

    private BooleanFilter activo;

    private Boolean distinct;

    public ApellidoCriteria() {}

    public ApellidoCriteria(ApellidoCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.valor = other.valor == null ? null : other.valor.copy();
        this.activo = other.activo == null ? null : other.activo.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ApellidoCriteria copy() {
        return new ApellidoCriteria(this);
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

    public StringFilter getValor() {
        return valor;
    }

    public StringFilter valor() {
        if (valor == null) {
            valor = new StringFilter();
        }
        return valor;
    }

    public void setValor(StringFilter valor) {
        this.valor = valor;
    }

    public BooleanFilter getActivo() {
        return activo;
    }

    public BooleanFilter activo() {
        if (activo == null) {
            activo = new BooleanFilter();
        }
        return activo;
    }

    public void setActivo(BooleanFilter activo) {
        this.activo = activo;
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
        final ApellidoCriteria that = (ApellidoCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(valor, that.valor) &&
            Objects.equals(activo, that.activo) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, valor, activo, distinct);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ApellidoCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (valor != null ? "valor=" + valor + ", " : "") +
            (activo != null ? "activo=" + activo + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
