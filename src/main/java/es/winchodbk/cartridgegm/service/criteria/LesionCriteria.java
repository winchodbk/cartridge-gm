package es.winchodbk.cartridgegm.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link es.winchodbk.cartridgegm.domain.Lesion} entity. This class is used
 * in {@link es.winchodbk.cartridgegm.web.rest.LesionResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /lesions?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LesionCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigo;

    private StringFilter nombreEs;

    private StringFilter nombreEn;

    private DoubleFilter probabilidad;

    private IntegerFilter duracionMinJornadas;

    private IntegerFilter duracionMaxJornadas;

    private IntegerFilter penalizacionRating;

    private BooleanFilter activo;

    private Boolean distinct;

    public LesionCriteria() {}

    public LesionCriteria(LesionCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.codigo = other.codigo == null ? null : other.codigo.copy();
        this.nombreEs = other.nombreEs == null ? null : other.nombreEs.copy();
        this.nombreEn = other.nombreEn == null ? null : other.nombreEn.copy();
        this.probabilidad = other.probabilidad == null ? null : other.probabilidad.copy();
        this.duracionMinJornadas = other.duracionMinJornadas == null ? null : other.duracionMinJornadas.copy();
        this.duracionMaxJornadas = other.duracionMaxJornadas == null ? null : other.duracionMaxJornadas.copy();
        this.penalizacionRating = other.penalizacionRating == null ? null : other.penalizacionRating.copy();
        this.activo = other.activo == null ? null : other.activo.copy();
        this.distinct = other.distinct;
    }

    @Override
    public LesionCriteria copy() {
        return new LesionCriteria(this);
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

    public DoubleFilter getProbabilidad() {
        return probabilidad;
    }

    public DoubleFilter probabilidad() {
        if (probabilidad == null) {
            probabilidad = new DoubleFilter();
        }
        return probabilidad;
    }

    public void setProbabilidad(DoubleFilter probabilidad) {
        this.probabilidad = probabilidad;
    }

    public IntegerFilter getDuracionMinJornadas() {
        return duracionMinJornadas;
    }

    public IntegerFilter duracionMinJornadas() {
        if (duracionMinJornadas == null) {
            duracionMinJornadas = new IntegerFilter();
        }
        return duracionMinJornadas;
    }

    public void setDuracionMinJornadas(IntegerFilter duracionMinJornadas) {
        this.duracionMinJornadas = duracionMinJornadas;
    }

    public IntegerFilter getDuracionMaxJornadas() {
        return duracionMaxJornadas;
    }

    public IntegerFilter duracionMaxJornadas() {
        if (duracionMaxJornadas == null) {
            duracionMaxJornadas = new IntegerFilter();
        }
        return duracionMaxJornadas;
    }

    public void setDuracionMaxJornadas(IntegerFilter duracionMaxJornadas) {
        this.duracionMaxJornadas = duracionMaxJornadas;
    }

    public IntegerFilter getPenalizacionRating() {
        return penalizacionRating;
    }

    public IntegerFilter penalizacionRating() {
        if (penalizacionRating == null) {
            penalizacionRating = new IntegerFilter();
        }
        return penalizacionRating;
    }

    public void setPenalizacionRating(IntegerFilter penalizacionRating) {
        this.penalizacionRating = penalizacionRating;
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
        final LesionCriteria that = (LesionCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigo, that.codigo) &&
            Objects.equals(nombreEs, that.nombreEs) &&
            Objects.equals(nombreEn, that.nombreEn) &&
            Objects.equals(probabilidad, that.probabilidad) &&
            Objects.equals(duracionMinJornadas, that.duracionMinJornadas) &&
            Objects.equals(duracionMaxJornadas, that.duracionMaxJornadas) &&
            Objects.equals(penalizacionRating, that.penalizacionRating) &&
            Objects.equals(activo, that.activo) &&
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
            probabilidad,
            duracionMinJornadas,
            duracionMaxJornadas,
            penalizacionRating,
            activo,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LesionCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (codigo != null ? "codigo=" + codigo + ", " : "") +
            (nombreEs != null ? "nombreEs=" + nombreEs + ", " : "") +
            (nombreEn != null ? "nombreEn=" + nombreEn + ", " : "") +
            (probabilidad != null ? "probabilidad=" + probabilidad + ", " : "") +
            (duracionMinJornadas != null ? "duracionMinJornadas=" + duracionMinJornadas + ", " : "") +
            (duracionMaxJornadas != null ? "duracionMaxJornadas=" + duracionMaxJornadas + ", " : "") +
            (penalizacionRating != null ? "penalizacionRating=" + penalizacionRating + ", " : "") +
            (activo != null ? "activo=" + activo + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
