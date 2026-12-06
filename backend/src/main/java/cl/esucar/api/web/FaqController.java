package cl.esucar.api.web;

import cl.esucar.api.model.PreguntaFaq;
import cl.esucar.api.repository.PreguntaFaqRepository;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Banco de preguntas frecuentes (metodologia, citacion y formato). */
@RestController
@RequestMapping("/api/faq")
public class FaqController {

    private final PreguntaFaqRepository repositorio;

    public FaqController(PreguntaFaqRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<PreguntaFaq> listar(@RequestParam(required = false) String categoria) {
        if (categoria == null || categoria.isBlank() || categoria.equalsIgnoreCase("todas")) {
            return repositorio.findAll(Sort.by("id"));
        }
        return repositorio.findByCategoriaIgnoreCaseOrderByIdAsc(categoria.trim());
    }
}
