package es.winchodbk.cartridgegm.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

/**
 * A Lesion.
 */
@Entity
@Table(name = "lesion")
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Lesion implements Serializable {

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
    @DecimalMin(value = "0")
    @DecimalMax(value = "1")
    @Column(name = "probabilidad", nullable = false)
    private Double probabilidad;

    @NotNull
    @Min(value = 1)
    @Max(value = 60)
    @Column(name = "duracion_min_jornadas", nullable = false)
    private Integer duracionMinJornadas;

    @NotNull
    @Min(value = 1)
    @Max(value = 60)
    @Column(name = "duracion_max_jornadas", nullable = false)
    private Integer duracionMaxJornadas;

    @NotNull
    @Min(value = 0)
    @Max(value = 30)
    @Column(name = "penalizacion_rating", nullable = false)
    private Integer penalizacionRating;

    @Column(name = "activo")
    private Boolean activo;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Lesion id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public Lesion codigo(String codigo) {
        this.setCodigo(codigo);
        return this;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreEs() {
        return this.nombreEs;
    }

    public Lesion nombreEs(String nombreEs) {
        this.setNombreEs(nombreEs);
        return this;
    }

    public void setNombreEs(String nombreEs) {
        this.nombreEs = nombreEs;
    }

    public String getNombreEn() {
        return this.nombreEn;
    }

    public Lesion nombreEn(String nombreEn) {
        this.setNombreEn(nombreEn);
        return this;
    }

    public void setNombreEn(String nombreEn) {
        this.nombreEn = nombreEn;
    }

    public Double getProbabilidad() {
        return this.probabilidad;
    }

    public Lesion probabilidad(Double probabilidad) {
        this.setProbabilidad(probabilidad);
        return this;
    }

    public void setProbabilidad(Double probabilidad) {
        this.probabilidad = probabilidad;
    }

    public Integer getDuracionMinJornadas() {
        return this.duracionMinJornadas;
    }

    public Lesion duracionMinJornadas(Integer duracionMinJornadas) {
        this.setDuracionMinJornadas(duracionMinJornadas);
        return this;
    }

    public void setDuracionMinJornadas(Integer duracionMinJornadas) {
        this.duracionMinJornadas = duracionMinJornadas;
    }

    public Integer getDuracionMaxJornadas() {
        return this.duracionMaxJornadas;
    }

    public Lesion duracionMaxJornadas(Integer duracionMaxJornadas) {
        this.setDuracionMaxJornadas(duracionMaxJornadas);
        return this;
    }

    public void setDuracionMaxJornadas(Integer duracionMaxJornadas) {
        this.duracionMaxJornadas = duracionMaxJornadas;
    }

    public Integer getPenalizacionRating() {
        return this.penalizacionRating;
    }

    public Lesion penalizacionRating(Integer penalizacionRating) {
        this.setPenalizacionRating(penalizacionRating);
        return this;
    }

    public void setPenalizacionRating(Integer penalizacionRating) {
        this.penalizacionRating = penalizacionRating;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public Lesion activo(Boolean activo) {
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
        if (!(o instanceof Lesion)) {
            return false;
        }
        return getId() != null && getId().equals(((Lesion) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Lesion{" +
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
