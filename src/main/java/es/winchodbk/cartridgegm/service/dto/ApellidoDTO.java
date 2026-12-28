package es.winchodbk.cartridgegm.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link es.winchodbk.cartridgegm.domain.Apellido} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ApellidoDTO implements Serializable {

    private Long id;

    @NotNull
    private String valor;

    private Boolean activo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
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
        if (!(o instanceof ApellidoDTO)) {
            return false;
        }

        ApellidoDTO apellidoDTO = (ApellidoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, apellidoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ApellidoDTO{" +
            "id=" + getId() +
            ", valor='" + getValor() + "'" +
            ", activo='" + getActivo() + "'" +
            "}";
    }
}
