package cl.esucar.api.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.FetchType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

/** Etapa / hito de la guia metodologica del Trabajo de Titulo. */
@Entity
@Table(name = "hitos")
public class Hito {

    @Id
    private Integer id;

    @Column(nullable = false, length = 200)
    private String titulo;

    @Column(nullable = false, length = 500)
    private String objetivo;

    @Column(nullable = false, length = 4000)
    private String descripcion;

    @Column(name = "formato_requerido", nullable = false, length = 2000)
    private String formatoRequerido;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hito_criterios", joinColumns = @JoinColumn(name = "hito_id"))
    @Column(name = "criterio", length = 500)
    private List<String> criterios = new ArrayList<>();

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "hito_consejos", joinColumns = @JoinColumn(name = "hito_id"))
    @Column(name = "consejo", length = 500)
    private List<String> consejos = new ArrayList<>();

    protected Hito() {
    }

    public Integer getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getObjetivo() { return objetivo; }
    public String getDescripcion() { return descripcion; }
    public String getFormatoRequerido() { return formatoRequerido; }
    public List<String> getCriterios() { return criterios; }
    public List<String> getConsejos() { return consejos; }
}
