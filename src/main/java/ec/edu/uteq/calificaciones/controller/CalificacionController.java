package ec.edu.uteq.calificaciones.controller;

import ec.edu.uteq.calificaciones.dto.CalificacionPatchRequest;
import ec.edu.uteq.calificaciones.dto.CalificacionRequest;
import ec.edu.uteq.calificaciones.dto.CalificacionResponse;
import ec.edu.uteq.calificaciones.service.CalificacionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/calificaciones")
public class CalificacionController {

    private final CalificacionService service;

    public CalificacionController(CalificacionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<CalificacionResponse>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CalificacionResponse> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<CalificacionResponse> crear(@Valid @RequestBody CalificacionRequest request) {
        CalificacionResponse creada = service.crear(request);
        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creada.getId())
                .toUri();
        return ResponseEntity.created(ubicacion).body(creada);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CalificacionResponse> actualizarCompleto(
            @PathVariable Long id,
            @Valid @RequestBody CalificacionRequest request) {
        return ResponseEntity.ok(service.actualizarCompleto(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CalificacionResponse> actualizarParcial(
            @PathVariable Long id,
            @Valid @RequestBody CalificacionPatchRequest request) {
        return ResponseEntity.ok(service.actualizarParcial(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/activos")
    public ResponseEntity<List<CalificacionResponse>> listarActivos() {
        return ResponseEntity.ok(service.listarActivos());
    }

    @GetMapping("/total")
    public ResponseEntity<Object> contarTotal() {
        return ResponseEntity.ok(Map.of("total", service.contarTotal()));
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<CalificacionResponse>> buscar(@RequestParam String valor) {
        return ResponseEntity.ok(service.buscarPorEstudiante(valor));
    }

    @GetMapping("/filtrar")
    public ResponseEntity<List<CalificacionResponse>> filtrar(@RequestParam String criterio) {
        return ResponseEntity.ok(service.filtrarPorAsignatura(criterio));
    }
}
