package cl.esucar.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/** Pregunta frecuente del banco de consultas metodologicas y de formato. */
@Entity
@Table(name = "faq")
public class PreguntaFaq {

    @Id
    private Integer id;

    @Column(nullable = false, length = 300)
    private String pregunta;

    @Column(nullable = false, length = 60)
    private String categoria;

    @Column(nullable = false, length = 3000)
    private String respuesta;

    protected PreguntaFaq() {
    }

    public Integer getId() { return id; }
    public String getPregunta() { return pregunta; }
    public String getCategoria() { return categoria; }
    public String getRespuesta() { return respuesta; }
}
