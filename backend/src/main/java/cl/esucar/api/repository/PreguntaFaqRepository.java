package cl.esucar.api.repository;

import cl.esucar.api.model.PreguntaFaq;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaFaqRepository extends JpaRepository<PreguntaFaq, Integer> {

    List<PreguntaFaq> findByCategoriaIgnoreCaseOrderByIdAsc(String categoria);
}
