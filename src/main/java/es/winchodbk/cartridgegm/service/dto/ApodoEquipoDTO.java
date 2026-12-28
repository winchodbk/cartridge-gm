package es.winchodbk.cartridgegm.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link es.winchodbk.cartridgegm.domain.ApodoEquipo} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ApodoEquipoDTO implements Serializable {

    private Long id;

    @NotNull
    private String nombre;

    private Boolean activo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
        if (!(o instanceof ApodoEquipoDTO)) {
            return false;
        }

        ApodoEquipoDTO apodoEquipoDTO = (ApodoEquipoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, apodoEquipoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ApodoEquipoDTO{" +
            "id=" + getId() +
            ", nombre='" + getNombre() + "'" +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
