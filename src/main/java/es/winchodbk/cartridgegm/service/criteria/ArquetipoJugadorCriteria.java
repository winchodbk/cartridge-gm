package es.winchodbk.cartridgegm.service.criteria;

import es.winchodbk.cartridgegm.domain.enumeration.Posicion;
import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link es.winchodbk.cartridgegm.domain.ArquetipoJugador} entity. This class is used
 * in {@link es.winchodbk.cartridgegm.web.rest.ArquetipoJugadorResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /arquetipo-jugadors?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ArquetipoJugadorCriteria implements Serializable, Criteria {

    /**
     * Class for filtering Posicion
     */
    public static class PosicionFilter extends Filter<Posicion> {

        public PosicionFilter() {}

        public PosicionFilter(PosicionFilter filter) {
            super(filter);
        }

        @Override
        public PosicionFilter copy() {
            return new PosicionFilter(this);
        }
    }

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigo;

    private PosicionFilter posicion;

    private StringFilter nombreEs;

    private StringFilter nombreEn;

    private IntegerFilter pesoAparicion;

    private IntegerFilter alturaMinCm;

    private IntegerFilter alturaMaxCm;

    private IntegerFilter pesoMinKg;

    private IntegerFilter pesoMaxKg;

    private IntegerFilter pesoTiroExt;

    private IntegerFilter pesoTiroInt;

    private IntegerFilter pesoPase;

    private IntegerFilter pesoDefensa;

    private IntegerFilter pesoRebote;

    private IntegerFilter pesoFisico;

    private BooleanFilter activo;

    private Boolean distinct;

    public ArquetipoJugadorCriteria() {}

    public ArquetipoJugadorCriteria(ArquetipoJugadorCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.codigo = other.codigo == null ? null : other.codigo.copy();
        this.posicion = other.posicion == null ? null : other.posicion.copy();
        this.nombreEs = other.nombreEs == null ? null : other.nombreEs.copy();
        this.nombreEn = other.nombreEn == null ? null : other.nombreEn.copy();
        this.pesoAparicion = other.pesoAparicion == null ? null : other.pesoAparicion.copy();
        this.alturaMinCm = other.alturaMinCm == null ? null : other.alturaMinCm.copy();
        this.alturaMaxCm = other.alturaMaxCm == null ? null : other.alturaMaxCm.copy();
        this.pesoMinKg = other.pesoMinKg == null ? null : other.pesoMinKg.copy();
        this.pesoMaxKg = other.pesoMaxKg == null ? null : other.pesoMaxKg.copy();
        this.pesoTiroExt = other.pesoTiroExt == null ? null : other.pesoTiroExt.copy();
        this.pesoTiroInt = other.pesoTiroInt == null ? null : other.pesoTiroInt.copy();
        this.pesoPase = other.pesoPase == null ? null : other.pesoPase.copy();
        this.pesoDefensa = other.pesoDefensa == null ? null : other.pesoDefensa.copy();
        this.pesoRebote = other.pesoRebote == null ? null : other.pesoRebote.copy();
        this.pesoFisico = other.pesoFisico == null ? null : other.pesoFisico.copy();
        this.activo = other.activo == null ? null : other.activo.copy();
        this.distinct = other.distinct;
    }

    @Override
    public ArquetipoJugadorCriteria copy() {
        return new ArquetipoJugadorCriteria(this);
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

    public PosicionFilter getPosicion() {
        return posicion;
    }

    public PosicionFilter posicion() {
        if (posicion == null) {
            posicion = new PosicionFilter();
        }
        return posicion;
    }

    public void setPosicion(PosicionFilter posicion) {
        this.posicion = posicion;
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

    public IntegerFilter getPesoAparicion() {
        return pesoAparicion;
    }

    public IntegerFilter pesoAparicion() {
        if (pesoAparicion == null) {
            pesoAparicion = new IntegerFilter();
        }
        return pesoAparicion;
    }

    public void setPesoAparicion(IntegerFilter pesoAparicion) {
        this.pesoAparicion = pesoAparicion;
    }

    public IntegerFilter getAlturaMinCm() {
        return alturaMinCm;
    }

    public IntegerFilter alturaMinCm() {
        if (alturaMinCm == null) {
            alturaMinCm = new IntegerFilter();
        }
        return alturaMinCm;
    }

    public void setAlturaMinCm(IntegerFilter alturaMinCm) {
        this.alturaMinCm = alturaMinCm;
    }

    public IntegerFilter getAlturaMaxCm() {
        return alturaMaxCm;
    }

    public IntegerFilter alturaMaxCm() {
        if (alturaMaxCm == null) {
            alturaMaxCm = new IntegerFilter();
        }
        return alturaMaxCm;
    }

    public void setAlturaMaxCm(IntegerFilter alturaMaxCm) {
        this.alturaMaxCm = alturaMaxCm;
    }

    public IntegerFilter getPesoMinKg() {
        return pesoMinKg;
    }

    public IntegerFilter pesoMinKg() {
        if (pesoMinKg == null) {
            pesoMinKg = new IntegerFilter();
        }
        return pesoMinKg;
    }

    public void setPesoMinKg(IntegerFilter pesoMinKg) {
        this.pesoMinKg = pesoMinKg;
    }

    public IntegerFilter getPesoMaxKg() {
        return pesoMaxKg;
    }

    public IntegerFilter pesoMaxKg() {
        if (pesoMaxKg == null) {
            pesoMaxKg = new IntegerFilter();
        }
        return pesoMaxKg;
    }

    public void setPesoMaxKg(IntegerFilter pesoMaxKg) {
        this.pesoMaxKg = pesoMaxKg;
    }

    public IntegerFilter getPesoTiroExt() {
        return pesoTiroExt;
    }

    public IntegerFilter pesoTiroExt() {
        if (pesoTiroExt == null) {
            pesoTiroExt = new IntegerFilter();
        }
        return pesoTiroExt;
    }

    public void setPesoTiroExt(IntegerFilter pesoTiroExt) {
        this.pesoTiroExt = pesoTiroExt;
    }

    public IntegerFilter getPesoTiroInt() {
        return pesoTiroInt;
    }

    public IntegerFilter pesoTiroInt() {
        if (pesoTiroInt == null) {
            pesoTiroInt = new IntegerFilter();
        }
        return pesoTiroInt;
    }

    public void setPesoTiroInt(IntegerFilter pesoTiroInt) {
        this.pesoTiroInt = pesoTiroInt;
    }

    public IntegerFilter getPesoPase() {
        return pesoPase;
    }

    public IntegerFilter pesoPase() {
        if (pesoPase == null) {
            pesoPase = new IntegerFilter();
        }
        return pesoPase;
    }

    public void setPesoPase(IntegerFilter pesoPase) {
        this.pesoPase = pesoPase;
    }

    public IntegerFilter getPesoDefensa() {
        return pesoDefensa;
    }

    public IntegerFilter pesoDefensa() {
        if (pesoDefensa == null) {
            pesoDefensa = new IntegerFilter();
        }
        return pesoDefensa;
    }

    public void setPesoDefensa(IntegerFilter pesoDefensa) {
        this.pesoDefensa = pesoDefensa;
    }

    public IntegerFilter getPesoRebote() {
        return pesoRebote;
    }

    public IntegerFilter pesoRebote() {
        if (pesoRebote == null) {
            pesoRebote = new IntegerFilter();
        }
        return pesoRebote;
    }

    public void setPesoRebote(IntegerFilter pesoRebote) {
        this.pesoRebote = pesoRebote;
    }

    public IntegerFilter getPesoFisico() {
        return pesoFisico;
    }

    public IntegerFilter pesoFisico() {
        if (pesoFisico == null) {
            pesoFisico = new IntegerFilter();
        }
        return pesoFisico;
    }

    public void setPesoFisico(IntegerFilter pesoFisico) {
        this.pesoFisico = pesoFisico;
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
        final ArquetipoJugadorCriteria that = (ArquetipoJugadorCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigo, that.codigo) &&
            Objects.equals(posicion, that.posicion) &&
            Objects.equals(nombreEs, that.nombreEs) &&
            Objects.equals(nombreEn, that.nombreEn) &&
            Objects.equals(pesoAparicion, that.pesoAparicion) &&
            Objects.equals(alturaMinCm, that.alturaMinCm) &&
            Objects.equals(alturaMaxCm, that.alturaMaxCm) &&
            Objects.equals(pesoMinKg, that.pesoMinKg) &&
            Objects.equals(pesoMaxKg, that.pesoMaxKg) &&
            Objects.equals(pesoTiroExt, that.pesoTiroExt) &&
            Objects.equals(pesoTiroInt, that.pesoTiroInt) &&
            Objects.equals(pesoPase, that.pesoPase) &&
            Objects.equals(pesoDefensa, that.pesoDefensa) &&
            Objects.equals(pesoRebote, that.pesoRebote) &&
            Objects.equals(pesoFisico, that.pesoFisico) &&
            Objects.equals(activo, that.activo) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigo,
            posicion,
            nombreEs,
            nombreEn,
            pesoAparicion,
            alturaMinCm,
            alturaMaxCm,
            pesoMinKg,
            pesoMaxKg,
            pesoTiroExt,
            pesoTiroInt,
            pesoPase,
            pesoDefensa,
            pesoRebote,
            pesoFisico,
            activo,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ArquetipoJugadorCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (codigo != null ? "codigo=" + codigo + ", " : "") +
            (posicion != null ? "posicion=" + posicion + ", " : "") +
            (nombreEs != null ? "nombreEs=" + nombreEs + ", " : "") +
            (nombreEn != null ? "nombreEn=" + nombreEn + ", " : "") +
            (pesoAparicion != null ? "pesoAparicion=" + pesoAparicion + ", " : "") +
            (alturaMinCm != null ? "alturaMinCm=" + alturaMinCm + ", " : "") +
            (alturaMaxCm != null ? "alturaMaxCm=" + alturaMaxCm + ", " : "") +
            (pesoMinKg != null ? "pesoMinKg=" + pesoMinKg + ", " : "") +
            (pesoMaxKg != null ? "pesoMaxKg=" + pesoMaxKg + ", " : "") +
            (pesoTiroExt != null ? "pesoTiroExt=" + pesoTiroExt + ", " : "") +
            (pesoTiroInt != null ? "pesoTiroInt=" + pesoTiroInt + ", " : "") +
            (pesoPase != null ? "pesoPase=" + pesoPase + ", " : "") +
            (pesoDefensa != null ? "pesoDefensa=" + pesoDefensa + ", " : "") +
            (pesoRebote != null ? "pesoRebote=" + pesoRebote + ", " : "") +
            (pesoFisico != null ? "pesoFisico=" + pesoFisico + ", " : "") +
            (activo != null ? "activo=" + activo + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
