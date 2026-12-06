package cl.esucar.api.repository;

import cl.esucar.api.model.Entregable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EntregableRepository extends JpaRepository<Entregable, Long> {

    List<Entregable> findAllByOrderByCreadoEnDesc();
}
