package es.winchodbk.cartridgegm.service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * A DTO for the {@link es.winchodbk.cartridgegm.domain.EstiloJuego} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class EstiloJuegoDTO implements Serializable {

    private Long id;

    @NotNull
    private String codigo;

    @NotNull
    private String nombreEs;

    @NotNull
    private String nombreEn;

    @NotNull
    @Size(max = 500)
    private String descripcionEs;

    @NotNull
    @Size(max = 500)
    private String descripcionEn;

    @NotNull
    @DecimalMin(value = "0.5")
    @DecimalMax(value = "2")
    private Double ritmo;

    @NotNull
    @DecimalMin(value = "0.5")
    @DecimalMax(value = "2")
    private Double multiplicadorDefensa;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer pesoAtaqueTiroExt;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer pesoAtaqueTiroInt;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer pesoAtaquePase;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer pesoAtaqueRebote;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer pesoPuntosTiroExt;

    @NotNull
    @Min(value = 0)
    @Max(value = 100)
    private Integer pesoPuntosTiroInt;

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

    public String getDescripcionEs() {
        return descripcionEs;
    }

    public void setDescripcionEs(String descripcionEs) {
        this.descripcionEs = descripcionEs;
    }

    public String getDescripcionEn() {
        return descripcionEn;
    }

    public void setDescripcionEn(String descripcionEn) {
        this.descripcionEn = descripcionEn;
    }

    public Double getRitmo() {
        return ritmo;
    }

    public void setRitmo(Double ritmo) {
        this.ritmo = ritmo;
    }

    public Double getMultiplicadorDefensa() {
        return multiplicadorDefensa;
    }

    public void setMultiplicadorDefensa(Double multiplicadorDefensa) {
        this.multiplicadorDefensa = multiplicadorDefensa;
    }

    public Integer getPesoAtaqueTiroExt() {
        return pesoAtaqueTiroExt;
    }

    public void setPesoAtaqueTiroExt(Integer pesoAtaqueTiroExt) {
        this.pesoAtaqueTiroExt = pesoAtaqueTiroExt;
    }

    public Integer getPesoAtaqueTiroInt() {
        return pesoAtaqueTiroInt;
    }

    public void setPesoAtaqueTiroInt(Integer pesoAtaqueTiroInt) {
        this.pesoAtaqueTiroInt = pesoAtaqueTiroInt;
    }

    public Integer getPesoAtaquePase() {
        return pesoAtaquePase;
    }

    public void setPesoAtaquePase(Integer pesoAtaquePase) {
        this.pesoAtaquePase = pesoAtaquePase;
    }

    public Integer getPesoAtaqueRebote() {
        return pesoAtaqueRebote;
    }

    public void setPesoAtaqueRebote(Integer pesoAtaqueRebote) {
        this.pesoAtaqueRebote = pesoAtaqueRebote;
    }

    public Integer getPesoPuntosTiroExt() {
        return pesoPuntosTiroExt;
    }

    public void setPesoPuntosTiroExt(Integer pesoPuntosTiroExt) {
        this.pesoPuntosTiroExt = pesoPuntosTiroExt;
    }

    public Integer getPesoPuntosTiroInt() {
        return pesoPuntosTiroInt;
    }

    public void setPesoPuntosTiroInt(Integer pesoPuntosTiroInt) {
        this.pesoPuntosTiroInt = pesoPuntosTiroInt;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    @JsonIgnore
    @AssertTrue(message = "pesosACero")
    public boolean isPesosAtaqueValidos() {
        return algunoPositivo(pesoAtaqueTiroExt, pesoAtaqueTiroInt, pesoAtaquePase, pesoAtaqueRebote);
    }

    @JsonIgnore
    @AssertTrue(message = "pesosACero")
    public boolean isPesosPuntosValidos() {
        return algunoPositivo(pesoPuntosTiroExt, pesoPuntosTiroInt);
    }

    /** Los pesos son relativos y el juego divide por su suma. Un nulo ya lo rechaza {@link NotNull}. */
    private static boolean algunoPositivo(Integer... pesos) {
        return Stream.of(pesos).anyMatch(peso -> peso == null || peso > 0);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EstiloJuegoDTO)) {
            return false;
        }

        EstiloJuegoDTO estiloJuegoDTO = (EstiloJuegoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, estiloJuegoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "EstiloJuegoDTO{" +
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
