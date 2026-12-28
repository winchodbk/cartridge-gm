package es.winchodbk.cartridgegm.service.dto;

import es.winchodbk.cartridgegm.domain.enumeration.Posicion;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link es.winchodbk.cartridgegm.domain.ArquetipoJugador} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ArquetipoJugadorDTO implements Serializable {

    private Long id;

    @NotNull
    private String codigo;

    @NotNull
    private Posicion posicion;

    @NotNull
    private String nombreEs;

    @NotNull
    private String nombreEn;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoAparicion;

    @NotNull
    @Min(value = 170)
    @Max(value = 235)
    private Integer alturaMinCm;

    @NotNull
    @Min(value = 170)
    @Max(value = 235)
    private Integer alturaMaxCm;

    @NotNull
    @Min(value = 65)
    @Max(value = 160)
    private Integer pesoMinKg;

    @NotNull
    @Min(value = 65)
    @Max(value = 160)
    private Integer pesoMaxKg;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoTiroExt;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoTiroInt;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoPase;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoDefensa;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoRebote;

    @NotNull
    @Min(value = 1)
    @Max(value = 100)
    private Integer pesoFisico;

    private Boolean activo;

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

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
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

    public Integer getPesoAparicion() {
        return pesoAparicion;
    }

    public void setPesoAparicion(Integer pesoAparicion) {
        this.pesoAparicion = pesoAparicion;
    }

    public Integer getAlturaMinCm() {
        return alturaMinCm;
    }

    public void setAlturaMinCm(Integer alturaMinCm) {
        this.alturaMinCm = alturaMinCm;
    }

    public Integer getAlturaMaxCm() {
        return alturaMaxCm;
    }

    public void setAlturaMaxCm(Integer alturaMaxCm) {
        this.alturaMaxCm = alturaMaxCm;
    }

    public Integer getPesoMinKg() {
        return pesoMinKg;
    }

    public void setPesoMinKg(Integer pesoMinKg) {
        this.pesoMinKg = pesoMinKg;
    }

    public Integer getPesoMaxKg() {
        return pesoMaxKg;
    }

    public void setPesoMaxKg(Integer pesoMaxKg) {
        this.pesoMaxKg = pesoMaxKg;
    }

    public Integer getPesoTiroExt() {
        return pesoTiroExt;
    }

    public void setPesoTiroExt(Integer pesoTiroExt) {
        this.pesoTiroExt = pesoTiroExt;
    }

    public Integer getPesoTiroInt() {
        return pesoTiroInt;
    }

    public void setPesoTiroInt(Integer pesoTiroInt) {
        this.pesoTiroInt = pesoTiroInt;
    }

    public Integer getPesoPase() {
        return pesoPase;
    }

    public void setPesoPase(Integer pesoPase) {
        this.pesoPase = pesoPase;
    }

    public Integer getPesoDefensa() {
        return pesoDefensa;
    }

    public void setPesoDefensa(Integer pesoDefensa) {
        this.pesoDefensa = pesoDefensa;
    }

    public Integer getPesoRebote() {
        return pesoRebote;
    }

    public void setPesoRebote(Integer pesoRebote) {
        this.pesoRebote = pesoRebote;
    }

    public Integer getPesoFisico() {
        return pesoFisico;
    }

    public void setPesoFisico(Integer pesoFisico) {
        this.pesoFisico = pesoFisico;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ArquetipoJugadorDTO)) {
            return false;
        }

        ArquetipoJugadorDTO arquetipoJugadorDTO = (ArquetipoJugadorDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, arquetipoJugadorDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ArquetipoJugadorDTO{" +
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
