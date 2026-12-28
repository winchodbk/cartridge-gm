package es.winchodbk.cartridgegm.service.criteria;

import java.io.Serializable;
import java.util.Objects;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link es.winchodbk.cartridgegm.domain.EstiloJuego} entity. This class is used
 * in {@link es.winchodbk.cartridgegm.web.rest.EstiloJuegoResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /estilo-juegos?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EstiloJuegoCriteria implements Serializable, Criteria {

    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigo;

    private StringFilter nombreEs;

    private StringFilter nombreEn;

    private StringFilter descripcionEs;

    private StringFilter descripcionEn;

    private DoubleFilter ritmo;

    private DoubleFilter multiplicadorDefensa;

    private IntegerFilter pesoAtaqueTiroExt;

    private IntegerFilter pesoAtaqueTiroInt;

    private IntegerFilter pesoAtaquePase;

    private IntegerFilter pesoAtaqueRebote;

    private IntegerFilter pesoPuntosTiroExt;

    private IntegerFilter pesoPuntosTiroInt;

    private BooleanFilter activo;

    private Boolean distinct;

    public EstiloJuegoCriteria() {}

    public EstiloJuegoCriteria(EstiloJuegoCriteria other) {
        this.id = other.id == null ? null : other.id.copy();
        this.codigo = other.codigo == null ? null : other.codigo.copy();
        this.nombreEs = other.nombreEs == null ? null : other.nombreEs.copy();
        this.nombreEn = other.nombreEn == null ? null : other.nombreEn.copy();
        this.descripcionEs = other.descripcionEs == null ? null : other.descripcionEs.copy();
        this.descripcionEn = other.descripcionEn == null ? null : other.descripcionEn.copy();
        this.ritmo = other.ritmo == null ? null : other.ritmo.copy();
        this.multiplicadorDefensa = other.multiplicadorDefensa == null ? null : other.multiplicadorDefensa.copy();
        this.pesoAtaqueTiroExt = other.pesoAtaqueTiroExt == null ? null : other.pesoAtaqueTiroExt.copy();
        this.pesoAtaqueTiroInt = other.pesoAtaqueTiroInt == null ? null : other.pesoAtaqueTiroInt.copy();
        this.pesoAtaquePase = other.pesoAtaquePase == null ? null : other.pesoAtaquePase.copy();
        this.pesoAtaqueRebote = other.pesoAtaqueRebote == null ? null : other.pesoAtaqueRebote.copy();
        this.pesoPuntosTiroExt = other.pesoPuntosTiroExt == null ? null : other.pesoPuntosTiroExt.copy();
        this.pesoPuntosTiroInt = other.pesoPuntosTiroInt == null ? null : other.pesoPuntosTiroInt.copy();
        this.activo = other.activo == null ? null : other.activo.copy();
        this.distinct = other.distinct;
    }

    @Override
    public EstiloJuegoCriteria copy() {
        return new EstiloJuegoCriteria(this);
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

    public StringFilter getDescripcionEs() {
        return descripcionEs;
    }

    public StringFilter descripcionEs() {
        if (descripcionEs == null) {
            descripcionEs = new StringFilter();
        }
        return descripcionEs;
    }

    public void setDescripcionEs(StringFilter descripcionEs) {
        this.descripcionEs = descripcionEs;
    }

    public StringFilter getDescripcionEn() {
        return descripcionEn;
    }

    public StringFilter descripcionEn() {
        if (descripcionEn == null) {
            descripcionEn = new StringFilter();
        }
        return descripcionEn;
    }

    public void setDescripcionEn(StringFilter descripcionEn) {
        this.descripcionEn = descripcionEn;
    }

    public DoubleFilter getRitmo() {
        return ritmo;
    }

    public DoubleFilter ritmo() {
        if (ritmo == null) {
            ritmo = new DoubleFilter();
        }
        return ritmo;
    }

    public void setRitmo(DoubleFilter ritmo) {
        this.ritmo = ritmo;
    }

    public DoubleFilter getMultiplicadorDefensa() {
        return multiplicadorDefensa;
    }

    public DoubleFilter multiplicadorDefensa() {
        if (multiplicadorDefensa == null) {
            multiplicadorDefensa = new DoubleFilter();
        }
        return multiplicadorDefensa;
    }

    public void setMultiplicadorDefensa(DoubleFilter multiplicadorDefensa) {
        this.multiplicadorDefensa = multiplicadorDefensa;
    }

    public IntegerFilter getPesoAtaqueTiroExt() {
        return pesoAtaqueTiroExt;
    }

    public IntegerFilter pesoAtaqueTiroExt() {
        if (pesoAtaqueTiroExt == null) {
            pesoAtaqueTiroExt = new IntegerFilter();
        }
        return pesoAtaqueTiroExt;
    }

    public void setPesoAtaqueTiroExt(IntegerFilter pesoAtaqueTiroExt) {
        this.pesoAtaqueTiroExt = pesoAtaqueTiroExt;
    }

    public IntegerFilter getPesoAtaqueTiroInt() {
        return pesoAtaqueTiroInt;
    }

    public IntegerFilter pesoAtaqueTiroInt() {
        if (pesoAtaqueTiroInt == null) {
            pesoAtaqueTiroInt = new IntegerFilter();
        }
        return pesoAtaqueTiroInt;
    }

    public void setPesoAtaqueTiroInt(IntegerFilter pesoAtaqueTiroInt) {
        this.pesoAtaqueTiroInt = pesoAtaqueTiroInt;
    }

    public IntegerFilter getPesoAtaquePase() {
        return pesoAtaquePase;
    }

    public IntegerFilter pesoAtaquePase() {
        if (pesoAtaquePase == null) {
            pesoAtaquePase = new IntegerFilter();
        }
        return pesoAtaquePase;
    }

    public void setPesoAtaquePase(IntegerFilter pesoAtaquePase) {
        this.pesoAtaquePase = pesoAtaquePase;
    }

    public IntegerFilter getPesoAtaqueRebote() {
        return pesoAtaqueRebote;
    }

    public IntegerFilter pesoAtaqueRebote() {
        if (pesoAtaqueRebote == null) {
            pesoAtaqueRebote = new IntegerFilter();
        }
        return pesoAtaqueRebote;
    }

    public void setPesoAtaqueRebote(IntegerFilter pesoAtaqueRebote) {
        this.pesoAtaqueRebote = pesoAtaqueRebote;
    }

    public IntegerFilter getPesoPuntosTiroExt() {
        return pesoPuntosTiroExt;
    }

    public IntegerFilter pesoPuntosTiroExt() {
        if (pesoPuntosTiroExt == null) {
            pesoPuntosTiroExt = new IntegerFilter();
        }
        return pesoPuntosTiroExt;
    }

    public void setPesoPuntosTiroExt(IntegerFilter pesoPuntosTiroExt) {
        this.pesoPuntosTiroExt = pesoPuntosTiroExt;
    }

    public IntegerFilter getPesoPuntosTiroInt() {
        return pesoPuntosTiroInt;
    }

    public IntegerFilter pesoPuntosTiroInt() {
        if (pesoPuntosTiroInt == null) {
            pesoPuntosTiroInt = new IntegerFilter();
        }
        return pesoPuntosTiroInt;
    }

    public void setPesoPuntosTiroInt(IntegerFilter pesoPuntosTiroInt) {
        this.pesoPuntosTiroInt = pesoPuntosTiroInt;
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
        final EstiloJuegoCriteria that = (EstiloJuegoCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigo, that.codigo) &&
            Objects.equals(nombreEs, that.nombreEs) &&
            Objects.equals(nombreEn, that.nombreEn) &&
            Objects.equals(descripcionEs, that.descripcionEs) &&
            Objects.equals(descripcionEn, that.descripcionEn) &&
            Objects.equals(ritmo, that.ritmo) &&
            Objects.equals(multiplicadorDefensa, that.multiplicadorDefensa) &&
            Objects.equals(pesoAtaqueTiroExt, that.pesoAtaqueTiroExt) &&
            Objects.equals(pesoAtaqueTiroInt, that.pesoAtaqueTiroInt) &&
            Objects.equals(pesoAtaquePase, that.pesoAtaquePase) &&
            Objects.equals(pesoAtaqueRebote, that.pesoAtaqueRebote) &&
            Objects.equals(pesoPuntosTiroExt, that.pesoPuntosTiroExt) &&
            Objects.equals(pesoPuntosTiroInt, that.pesoPuntosTiroInt) &&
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
            descripcionEs,
            descripcionEn,
            ritmo,
            multiplicadorDefensa,
            pesoAtaqueTiroExt,
            pesoAtaqueTiroInt,
            pesoAtaquePase,
            pesoAtaqueRebote,
            pesoPuntosTiroExt,
            pesoPuntosTiroInt,
            activo,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EstiloJuegoCriteria{" +
            (id != null ? "id=" + id + ", " : "") +
            (codigo != null ? "codigo=" + codigo + ", " : "") +
            (nombreEs != null ? "nombreEs=" + nombreEs + ", " : "") +
            (nombreEn != null ? "nombreEn=" + nombreEn + ", " : "") +
            (descripcionEs != null ? "descripcionEs=" + descripcionEs + ", " : "") +
            (descripcionEn != null ? "descripcionEn=" + descripcionEn + ", " : "") +
            (ritmo != null ? "ritmo=" + ritmo + ", " : "") +
            (multiplicadorDefensa != null ? "multiplicadorDefensa=" + multiplicadorDefensa + ", " : "") +
            (pesoAtaqueTiroExt != null ? "pesoAtaqueTiroExt=" + pesoAtaqueTiroExt + ", " : "") +
            (pesoAtaqueTiroInt != null ? "pesoAtaqueTiroInt=" + pesoAtaqueTiroInt + ", " : "") +
            (pesoAtaquePase != null ? "pesoAtaquePase=" + pesoAtaquePase + ", " : "") +
            (pesoAtaqueRebote != null ? "pesoAtaqueRebote=" + pesoAtaqueRebote + ", " : "") +
            (pesoPuntosTiroExt != null ? "pesoPuntosTiroExt=" + pesoPuntosTiroExt + ", " : "") +
            (pesoPuntosTiroInt != null ? "pesoPuntosTiroInt=" + pesoPuntosTiroInt + ", " : "") +
            (activo != null ? "activo=" + activo + ", " : "") +
            (distinct != null ? "distinct=" + distinct + ", " : "") +
            "}";
    }
}
