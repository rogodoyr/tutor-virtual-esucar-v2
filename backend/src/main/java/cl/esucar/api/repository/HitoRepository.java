package cl.esucar.api.repository;

import cl.esucar.api.model.Hito;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HitoRepository extends JpaRepository<Hito, Integer> {
}
