package es.winchodbk.cartridgegm.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A EstiloJuego.
 */
@Entity
@Table(name = "estilo_juego")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EstiloJuego implements Serializable {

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
    @Size(max = 500)
    @Column(name = "descripcion_es", length = 500, nullable = false)
    private String descripcionEs;

    @NotNull
    @Size(max = 500)
    @Column(name = "descripcion_en", length = 500, nullable = false)
    private String descripcionEn;

    @NotNull
    @DecimalMin(value = "0.5")
    @DecimalMax(value = "2")
    @Column(name = "ritmo", nullable = false)
    private Double ritmo;

    @NotNull
    @DecimalMin(value = "0.5")
    @DecimalMax(value = "2")
    @Column(name = "multiplicador_defensa", nullable = false)
    private Double multiplicadorDefensa;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "peso_ataque_tiro_ext", nullable = false)
    private Integer pesoAtaqueTiroExt;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "peso_ataque_tiro_int", nullable = false)
    private Integer pesoAtaqueTiroInt;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "peso_ataque_pase", nullable = false)
    private Integer pesoAtaquePase;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "peso_ataque_rebote", nullable = false)
    private Integer pesoAtaqueRebote;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "peso_puntos_tiro_ext", nullable = false)
    private Integer pesoPuntosTiroExt;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "peso_puntos_tiro_int", nullable = false)
    private Integer pesoPuntosTiroInt;

    @Column(name = "activo")
    private Boolean activo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public EstiloJuego id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public EstiloJuego codigo(String codigo) {
        this.setCodigo(codigo);
        return this;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreEs() {
        return this.nombreEs;
    }

    public EstiloJuego nombreEs(String nombreEs) {
        this.setNombreEs(nombreEs);
        return this;
    }

    public void setNombreEs(String nombreEs) {
        this.nombreEs = nombreEs;
    }

    public String getNombreEn() {
        return this.nombreEn;
    }

    public EstiloJuego nombreEn(String nombreEn) {
        this.setNombreEn(nombreEn);
        return this;
    }

    public void setNombreEn(String nombreEn) {
        this.nombreEn = nombreEn;
    }

    public String getDescripcionEs() {
        return this.descripcionEs;
    }

    public EstiloJuego descripcionEs(String descripcionEs) {
        this.setDescripcionEs(descripcionEs);
        return this;
    }

    public void setDescripcionEs(String descripcionEs) {
        this.descripcionEs = descripcionEs;
    }

    public String getDescripcionEn() {
        return this.descripcionEn;
    }

    public EstiloJuego descripcionEn(String descripcionEn) {
        this.setDescripcionEn(descripcionEn);
        return this;
    }

    public void setDescripcionEn(String descripcionEn) {
        this.descripcionEn = descripcionEn;
    }

    public Double getRitmo() {
        return this.ritmo;
    }

    public EstiloJuego ritmo(Double ritmo) {
        this.setRitmo(ritmo);
        return this;
    }

    public void setRitmo(Double ritmo) {
        this.ritmo = ritmo;
    }

    public Double getMultiplicadorDefensa() {
        return this.multiplicadorDefensa;
    }

    public EstiloJuego multiplicadorDefensa(Double multiplicadorDefensa) {
        this.setMultiplicadorDefensa(multiplicadorDefensa);
        return this;
    }

    public void setMultiplicadorDefensa(Double multiplicadorDefensa) {
        this.multiplicadorDefensa = multiplicadorDefensa;
    }

    public Integer getPesoAtaqueTiroExt() {
        return this.pesoAtaqueTiroExt;
    }

    public EstiloJuego pesoAtaqueTiroExt(Integer pesoAtaqueTiroExt) {
        this.setPesoAtaqueTiroExt(pesoAtaqueTiroExt);
        return this;
    }

    public void setPesoAtaqueTiroExt(Integer pesoAtaqueTiroExt) {
        this.pesoAtaqueTiroExt = pesoAtaqueTiroExt;
    }

    public Integer getPesoAtaqueTiroInt() {
        return this.pesoAtaqueTiroInt;
    }

    public EstiloJuego pesoAtaqueTiroInt(Integer pesoAtaqueTiroInt) {
        this.setPesoAtaqueTiroInt(pesoAtaqueTiroInt);
        return this;
    }

    public void setPesoAtaqueTiroInt(Integer pesoAtaqueTiroInt) {
        this.pesoAtaqueTiroInt = pesoAtaqueTiroInt;
    }

    public Integer getPesoAtaquePase() {
        return this.pesoAtaquePase;
    }

    public EstiloJuego pesoAtaquePase(Integer pesoAtaquePase) {
        this.setPesoAtaquePase(pesoAtaquePase);
        return this;
    }

    public void setPesoAtaquePase(Integer pesoAtaquePase) {
        this.pesoAtaquePase = pesoAtaquePase;
    }

    public Integer getPesoAtaqueRebote() {
        return this.pesoAtaqueRebote;
    }

    public EstiloJuego pesoAtaqueRebote(Integer pesoAtaqueRebote) {
        this.setPesoAtaqueRebote(pesoAtaqueRebote);
        return this;
    }

    public void setPesoAtaqueRebote(Integer pesoAtaqueRebote) {
        this.pesoAtaqueRebote = pesoAtaqueRebote;
    }

    public Integer getPesoPuntosTiroExt() {
        return this.pesoPuntosTiroExt;
    }

    public EstiloJuego pesoPuntosTiroExt(Integer pesoPuntosTiroExt) {
        this.setPesoPuntosTiroExt(pesoPuntosTiroExt);
        return this;
    }

    public void setPesoPuntosTiroExt(Integer pesoPuntosTiroExt) {
        this.pesoPuntosTiroExt = pesoPuntosTiroExt;
    }

    public Integer getPesoPuntosTiroInt() {
        return this.pesoPuntosTiroInt;
    }

    public EstiloJuego pesoPuntosTiroInt(Integer pesoPuntosTiroInt) {
        this.setPesoPuntosTiroInt(pesoPuntosTiroInt);
        return this;
    }

    public void setPesoPuntosTiroInt(Integer pesoPuntosTiroInt) {
        this.pesoPuntosTiroInt = pesoPuntosTiroInt;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public EstiloJuego activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EstiloJuego)) {
            return false;
        }
        return getId() != null && getId().equals(((EstiloJuego) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EstiloJuego{" +
            "id=" + getId() +
            ", codigo='" + getCodigo() + "'" +
            ", nombreEs='" + getNombreEs() + "'" +
            ", nombreEn='" + getNombreEn() + "'" +
            ", descripcionEs='" + getDescripcionEs() + "'" +
            ", descripcionEn='" + getDescripcionEn() + "'" +
            ", ritmo=" + getRitmo() +
            ", multiplicadorDefensa=" + getMultiplicadorDefensa() +
            ", pesoAtaqueTiroExt=" + getPesoAtaqueTiroExt() +
            ", pesoAtaqueTiroInt=" + getPesoAtaqueTiroInt() +
            ", pesoAtaquePase=" + getPesoAtaquePase() +
            ", pesoAtaqueRebote=" + getPesoAtaqueRebote() +
            ", pesoPuntosTiroExt=" + getPesoPuntosTiroExt() +
            ", pesoPuntosTiroInt=" + getPesoPuntosTiroInt() +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
