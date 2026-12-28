package es.winchodbk.cartridgegm.service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link es.winchodbk.cartridgegm.domain.Lesion} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class LesionDTO implements Serializable {

    private Long id;

    @NotNull
    private String codigo;

    @NotNull
    private String nombreEs;

    @NotNull
    private String nombreEn;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "1")
    private Double probabilidad;

    @NotNull
    @Min(value = 1)
    @Max(value = 60)
    private Integer duracionMinJornadas;

    @NotNull
    @Min(value = 1)
    @Max(value = 60)
    private Integer duracionMaxJornadas;

    @NotNull
    @Min(value = 0)
    @Max(value = 30)
    private Integer penalizacionRating;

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

    public Double getProbabilidad() {
        return probabilidad;
    }

    public void setProbabilidad(Double probabilidad) {
        this.probabilidad = probabilidad;
    }

    public Integer getDuracionMinJornadas() {
        return duracionMinJornadas;
    }

    public void setDuracionMinJornadas(Integer duracionMinJornadas) {
        this.duracionMinJornadas = duracionMinJornadas;
    }

    public Integer getDuracionMaxJornadas() {
        return duracionMaxJornadas;
    }

    public void setDuracionMaxJornadas(Integer duracionMaxJornadas) {
        this.duracionMaxJornadas = duracionMaxJornadas;
    }

    public Integer getPenalizacionRating() {
        return penalizacionRating;
    }

    public void setPenalizacionRating(Integer penalizacionRating) {
        this.penalizacionRating = penalizacionRating;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @JsonIgnore
    @AssertTrue(message = "duracionDesordenada")
    public boolean isDuracionValida() {
        return duracionMinJornadas == null || duracionMaxJornadas == null || duracionMinJornadas <= duracionMaxJornadas;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LesionDTO)) {
            return false;
        }

        LesionDTO lesionDTO = (LesionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, lesionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "LesionDTO{" +
            "id=" + getId() +
            ", codigo='" + getCodigo() + "'" +
            ", nombreEs='" + getNombreEs() + "'" +
            ", nombreEn='" + getNombreEn() + "'" +
            ", probabilidad=" + getProbabilidad() +
            ", duracionMinJornadas=" + getDuracionMinJornadas() +
            ", duracionMaxJornadas=" + getDuracionMaxJornadas() +
            ", penalizacionRating=" + getPenalizacionRating() +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
