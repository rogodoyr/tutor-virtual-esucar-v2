package cl.esucar.api.web;

import cl.esucar.api.model.Entregable;
import cl.esucar.api.repository.EntregableRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Set;

/** Entregables enviados por los estudiantes al profesor guia. */
@RestController
@RequestMapping("/api/entregables")
public class EntregableController {

    private static final Set<String> ESTADOS_VALIDOS =
            Set.of("POR_INICIAR", "EN_DESARROLLO", "ENVIADO", "APROBADO");

    private final EntregableRepository repositorio;

    public EntregableController(EntregableRepository repositorio) {
        this.repositorio = repositorio;
    }

    @GetMapping
    public List<Entregable> listar() {
        return repositorio.findAllByOrderByCreadoEnDesc();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Entregable crear(@Valid @RequestBody EntregableRequest solicitud) {
        String estado = solicitud.estado() == null || solicitud.estado().isBlank()
                ? "POR_INICIAR"
                : solicitud.estado().trim().toUpperCase();

        if (!ESTADOS_VALIDOS.contains(estado)) {
            throw new IllegalArgumentException("Estado no valido: " + estado);
        }

        Entregable entregable = new Entregable(
                solicitud.titulo().trim(),
                solicitud.etapa().trim(),
                solicitud.descripcion().trim(),
                solicitud.fechaLimite(),
                estado
        );
        return repositorio.save(entregable);
    }

    /** Cuerpo del POST: mismo contrato que usa la app movil. */
    public record EntregableRequest(
            @NotBlank @Size(max = 200) String titulo,
            @NotBlank @Size(max = 200) String etapa,
            @NotBlank @Size(min = 10, max = 2000) String descripcion,
            @NotNull @Min(1) Long fechaLimite,
            String estado
    ) {
    }
}
