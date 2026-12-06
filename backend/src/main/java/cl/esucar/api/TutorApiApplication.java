package cl.esucar.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * API REST del Tutor Virtual ESUCAR.
 * Expone hitos metodologicos, preguntas frecuentes y entregables para la app movil.
 */
@SpringBootApplication
public class TutorApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TutorApiApplication.class, args);
    }
}
