package es.winchodbk.cartridgegm.domain;

import es.winchodbk.cartridgegm.domain.enumeration.Posicion;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A ArquetipoJugador.
 */
@Entity
@Table(name = "arquetipo_jugador")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ArquetipoJugador implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "codigo", nullable = false, unique = true)
    private String codigo;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "posicion", nullable = false)
    private Posicion posicion;

    @NotNull
    @Column(name = "nombre_es", nullable = false)
    private String nombreEs;

    @NotNull
    @Column(name = "nombre_en", nullable = false)
    private String nombreEn;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_aparicion", nullable = false)
    private Integer pesoAparicion;

    @NotNull
    @Min(value = 170)
    @Max(value = 235)
    @Column(name = "altura_min_cm", nullable = false)
    private Integer alturaMinCm;

    @NotNull
    @Min(value = 170)
    @Max(value = 235)
    @Column(name = "altura_max_cm", nullable = false)
    private Integer alturaMaxCm;

    @NotNull
    @Min(value = 65)
    @Max(value = 160)
    @Column(name = "peso_min_kg", nullable = false)
    private Integer pesoMinKg;

    @NotNull
    @Min(value = 65)
    @Max(value = 160)
    @Column(name = "peso_max_kg", nullable = false)
    private Integer pesoMaxKg;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_tiro_ext", nullable = false)
    private Integer pesoTiroExt;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_tiro_int", nullable = false)
    private Integer pesoTiroInt;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_pase", nullable = false)
    private Integer pesoPase;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_defensa", nullable = false)
    private Integer pesoDefensa;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_rebote", nullable = false)
    private Integer pesoRebote;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    @Column(name = "peso_fisico", nullable = false)
    private Integer pesoFisico;

    @Column(name = "activo")
    private Boolean activo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public ArquetipoJugador id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public ArquetipoJugador codigo(String codigo) {
        this.setCodigo(codigo);
        return this;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Posicion getPosicion() {
        return this.posicion;
    }

    public ArquetipoJugador posicion(Posicion posicion) {
        this.setPosicion(posicion);
        return this;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public String getNombreEs() {
        return this.nombreEs;
    }

    public ArquetipoJugador nombreEs(String nombreEs) {
        this.setNombreEs(nombreEs);
        return this;
    }

    public void setNombreEs(String nombreEs) {
        this.nombreEs = nombreEs;
    }

    public String getNombreEn() {
        return this.nombreEn;
    }

    public ArquetipoJugador nombreEn(String nombreEn) {
        this.setNombreEn(nombreEn);
        return this;
    }

    public void setNombreEn(String nombreEn) {
        this.nombreEn = nombreEn;
    }

    public Integer getPesoAparicion() {
        return this.pesoAparicion;
    }

    public ArquetipoJugador pesoAparicion(Integer pesoAparicion) {
        this.setPesoAparicion(pesoAparicion);
        return this;
    }

    public void setPesoAparicion(Integer pesoAparicion) {
        this.pesoAparicion = pesoAparicion;
    }

    public Integer getAlturaMinCm() {
        return this.alturaMinCm;
    }

    public ArquetipoJugador alturaMinCm(Integer alturaMinCm) {
        this.setAlturaMinCm(alturaMinCm);
        return this;
    }

    public void setAlturaMinCm(Integer alturaMinCm) {
        this.alturaMinCm = alturaMinCm;
    }

    public Integer getAlturaMaxCm() {
        return this.alturaMaxCm;
    }

    public ArquetipoJugador alturaMaxCm(Integer alturaMaxCm) {
        this.setAlturaMaxCm(alturaMaxCm);
        return this;
    }

    public void setAlturaMaxCm(Integer alturaMaxCm) {
        this.alturaMaxCm = alturaMaxCm;
    }

    public Integer getPesoMinKg() {
        return this.pesoMinKg;
    }

    public ArquetipoJugador pesoMinKg(Integer pesoMinKg) {
        this.setPesoMinKg(pesoMinKg);
        return this;
    }

    public void setPesoMinKg(Integer pesoMinKg) {
        this.pesoMinKg = pesoMinKg;
    }

    public Integer getPesoMaxKg() {
        return this.pesoMaxKg;
    }

    public ArquetipoJugador pesoMaxKg(Integer pesoMaxKg) {
        this.setPesoMaxKg(pesoMaxKg);
        return this;
    }

    public void setPesoMaxKg(Integer pesoMaxKg) {
        this.pesoMaxKg = pesoMaxKg;
    }

    public Integer getPesoTiroExt() {
        return this.pesoTiroExt;
    }

    public ArquetipoJugador pesoTiroExt(Integer pesoTiroExt) {
        this.setPesoTiroExt(pesoTiroExt);
        return this;
    }

    public void setPesoTiroExt(Integer pesoTiroExt) {
        this.pesoTiroExt = pesoTiroExt;
    }

    public Integer getPesoTiroInt() {
        return this.pesoTiroInt;
    }

    public ArquetipoJugador pesoTiroInt(Integer pesoTiroInt) {
        this.setPesoTiroInt(pesoTiroInt);
        return this;
    }

    public void setPesoTiroInt(Integer pesoTiroInt) {
        this.pesoTiroInt = pesoTiroInt;
    }

    public Integer getPesoPase() {
        return this.pesoPase;
    }

    public ArquetipoJugador pesoPase(Integer pesoPase) {
        this.setPesoPase(pesoPase);
        return this;
    }

    public void setPesoPase(Integer pesoPase) {
        this.pesoPase = pesoPase;
    }

    public Integer getPesoDefensa() {
        return this.pesoDefensa;
    }

    public ArquetipoJugador pesoDefensa(Integer pesoDefensa) {
        this.setPesoDefensa(pesoDefensa);
        return this;
    }

    public void setPesoDefensa(Integer pesoDefensa) {
        this.pesoDefensa = pesoDefensa;
    }

    public Integer getPesoRebote() {
        return this.pesoRebote;
    }

    public ArquetipoJugador pesoRebote(Integer pesoRebote) {
        this.setPesoRebote(pesoRebote);
        return this;
    }

    public void setPesoRebote(Integer pesoRebote) {
        this.pesoRebote = pesoRebote;
    }

    public Integer getPesoFisico() {
        return this.pesoFisico;
    }

    public ArquetipoJugador pesoFisico(Integer pesoFisico) {
        this.setPesoFisico(pesoFisico);
        return this;
    }

    public void setPesoFisico(Integer pesoFisico) {
        this.pesoFisico = pesoFisico;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public ArquetipoJugador activo(Boolean activo) {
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
        if (!(o instanceof ArquetipoJugador)) {
            return false;
        }
        return getId() != null && getId().equals(((ArquetipoJugador) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ArquetipoJugador{" +
            "id=" + getId() +
            ", codigo='" + getCodigo() + "'" +
            ", posicion='" + getPosicion() + "'" +
            ", nombreEs='" + getNombreEs() + "'" +
            ", nombreEn='" + getNombreEn() + "'" +
            ", pesoAparicion=" + getPesoAparicion() +
            ", alturaMinCm=" + getAlturaMinCm() +
            ", alturaMaxCm=" + getAlturaMaxCm() +
            ", pesoMinKg=" + getPesoMinKg() +
            ", pesoMaxKg=" + getPesoMaxKg() +
            ", pesoTiroExt=" + getPesoTiroExt() +
            ", pesoTiroInt=" + getPesoTiroInt() +
            ", pesoPase=" + getPesoPase() +
            ", pesoDefensa=" + getPesoDefensa() +
            ", pesoRebote=" + getPesoRebote() +
            ", pesoFisico=" + getPesoFisico() +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
