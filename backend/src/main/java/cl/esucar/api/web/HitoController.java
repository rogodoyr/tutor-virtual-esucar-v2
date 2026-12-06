package cl.esucar.api.web;

import cl.esucar.api.model.Hito;
import cl.esucar.api.repository.HitoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.NoSuchElementException;

/** Guia metodologica: hitos del Trabajo de Titulo. */
@RestController
@RequestMapping("/api/hitos")
public class HitoController {

    private final HitoRepository repositorio;

    public HitoController(HitoRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Hito> listar() {
        return repositorio.findAll(Sort.by("id"));
    }

    @GetMapping("/{id}")
    public Hito detalle(@PathVariable Integer id) {
        return repositorio.findById(id)
                .orElseThrow(() -> new NoSuchElementException("No existe el hito " + id));
    }
}
