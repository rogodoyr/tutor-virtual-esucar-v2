package cl.esucar.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

/** Entregable enviado por un estudiante al profesor guia. */
@Entity
@Table(name = "entregables")
public class Entregable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 200)
    private String etapa;

    @Column(nullable = false, length = 2000)
    private String descripcion;

    @Column(name = "fecha_limite", nullable = false)
    private Long fechaLimite;

    @Column(nullable = false, length = 40)
    private String estado;

    @Column(name = "creado_en", nullable = false)
    private Instant creadoEn = Instant.now();

    protected Entregable() {
    }

    public Entregable(String titulo, String etapa, String descripcion, Long fechaLimite, String estado) {
        this.titulo = titulo;
        this.etapa = etapa;
        this.descripcion = descripcion;
        this.fechaLimite = fechaLimite;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getEtapa() { return etapa; }
    public String getDescripcion() { return descripcion; }
    public Long getFechaLimite() { return fechaLimite; }
    public String getEstado() { return estado; }
    public Instant getCreadoEn() { return creadoEn; }
}
