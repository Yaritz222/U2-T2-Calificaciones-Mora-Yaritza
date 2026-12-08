package ec.edu.uteq.calificaciones.service;

import ec.edu.uteq.calificaciones.component.GeneradorCodigo;
import ec.edu.uteq.calificaciones.dto.CalificacionPatchRequest;
import ec.edu.uteq.calificaciones.dto.CalificacionRequest;
import ec.edu.uteq.calificaciones.dto.CalificacionResponse;
import ec.edu.uteq.calificaciones.error.CalificacionDuplicadaException;
import ec.edu.uteq.calificaciones.error.CalificacionNotFoundException;
import ec.edu.uteq.calificaciones.error.ReglaNegocioException;
import ec.edu.uteq.calificaciones.model.Calificacion;
import ec.edu.uteq.calificaciones.repository.CalificacionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CalificacionService {

    private final CalificacionRepository repository;
    private final GeneradorCodigo generadorCodigo;

    public CalificacionService(CalificacionRepository repository, GeneradorCodigo generadorCodigo) {
        this.repository = repository;
        this.generadorCodigo = generadorCodigo;
    }

    @Transactional
    public CalificacionResponse crear(CalificacionRequest request) {
        String codigoNormalizado = request.getCodigoActa().trim().toUpperCase();

        if (repository.existsByCodigoActa(codigoNormalizado)) {
            throw new CalificacionDuplicadaException(codigoNormalizado);
        }

        validarNotas(request.getNotaParcial(), request.getNotaFinal());

        Calificacion entidad = new Calificacion();
        entidad.setCodigoActa(codigoNormalizado);
        entidad.setEstudianteNombre(request.getEstudianteNombre().trim());
        entidad.setAsignatura(request.getAsignatura().trim());
        entidad.setPeriodoAcademico(request.getPeriodoAcademico().trim());
        entidad.setNotaParcial(request.getNotaParcial());
        entidad.setNotaFinal(request.getNotaFinal());
        entidad.setObservacion(resolverObservacion(request.getObservacion(), request.getNotaFinal()));
        entidad.setEstado(request.getEstado() != null ? request.getEstado() : true);

        Calificacion guardada = repository.save(entidad);
        return mapearAResponse(guardada);
    }

    @Transactional(readOnly = true)
    public List<CalificacionResponse> listar() {
        return repository.findAll().stream().map(this::mapearAResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<CalificacionResponse> listarActivos() {
        return repository.findByEstado(true).stream().map(this::mapearAResponse).toList();
    }

    @Transactional(readOnly = true)
    public long contarTotal() {
        return repository.count();
    }

    @Transactional(readOnly = true)
    public List<CalificacionResponse> buscarPorEstudiante(String valor) {
        if (valor == null || valor.isBlank()) {
            throw new ReglaNegocioException("El parametro 'valor' para busqueda es obligatorio");
        }
        return repository.findByEstudianteNombreContainingIgnoreCase(valor.trim())
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<CalificacionResponse> filtrarPorAsignatura(String criterio) {
        if (criterio == null || criterio.isBlank()) {
            throw new ReglaNegocioException("El parametro 'criterio' para filtrar es obligatorio");
        }
        return repository.findByAsignaturaContainingIgnoreCase(criterio.trim())
                .stream()
                .map(this::mapearAResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public CalificacionResponse obtenerPorId(Long id) {
        Calificacion calificacion = buscarEntidadPorId(id);
        return mapearAResponse(calificacion);
    }

    @Transactional(readOnly = true)
    public CalificacionResponse obtenerPorCodigoActa(String codigoActa) {
        String codigoNormalizado = codigoActa.trim().toUpperCase();
        Calificacion calificacion = repository.findByCodigoActa(codigoNormalizado)
                .orElseThrow(() -> new CalificacionNotFoundException(
                        "No existe una calificacion con el codigo de acta: " + codigoNormalizado));
        return mapearAResponse(calificacion);
    }

    @Transactional
    public CalificacionResponse actualizarCompleto(Long id, CalificacionRequest request) {
        Calificacion existente = buscarEntidadPorId(id);

        boolean nuevoEstado = request.getEstado() != null ? request.getEstado() : existente.isEstado();

        if (!existente.isEstado() && !nuevoEstado) {
            throw new ReglaNegocioException(
                    "No se puede modificar una calificacion inactiva (anulada). Active el registro primero.");
        }

        String codigoNormalizado = request.getCodigoActa().trim().toUpperCase();
        if (repository.existsByCodigoActaAndIdNot(codigoNormalizado, id)) {
            throw new CalificacionDuplicadaException(codigoNormalizado);
        }

        validarNotas(request.getNotaParcial(), request.getNotaFinal());

        existente.setCodigoActa(codigoNormalizado);
        existente.setEstudianteNombre(request.getEstudianteNombre().trim());
        existente.setAsignatura(request.getAsignatura().trim());
        existente.setPeriodoAcademico(request.getPeriodoAcademico().trim());
        existente.setNotaParcial(request.getNotaParcial());
        existente.setNotaFinal(request.getNotaFinal());
        existente.setObservacion(resolverObservacion(request.getObservacion(), request.getNotaFinal()));
        existente.setEstado(nuevoEstado);

        Calificacion actualizada = repository.save(existente);
        return mapearAResponse(actualizada);
    }

    @Transactional
    public CalificacionResponse actualizarParcial(Long id, CalificacionPatchRequest request) {
        Calificacion existente = buscarEntidadPorId(id);

        boolean vaAReactivar = request.getEstado() != null && request.getEstado();
        if (!existente.isEstado() && !vaAReactivar) {
            throw new ReglaNegocioException(
                    "No se puede actualizar parcialmente una calificacion inactiva sin reactivarla.");
        }

        if (request.getCodigoActa() != null && !request.getCodigoActa().isBlank()) {
            String codigoNormalizado = request.getCodigoActa().trim().toUpperCase();
            if (repository.existsByCodigoActaAndIdNot(codigoNormalizado, id)) {
                throw new CalificacionDuplicadaException(codigoNormalizado);
            }
            existente.setCodigoActa(codigoNormalizado);
        }

        if (request.getEstudianteNombre() != null && !request.getEstudianteNombre().isBlank()) {
            existente.setEstudianteNombre(request.getEstudianteNombre().trim());
        }

        if (request.getAsignatura() != null && !request.getAsignatura().isBlank()) {
            existente.setAsignatura(request.getAsignatura().trim());
        }

        if (request.getPeriodoAcademico() != null && !request.getPeriodoAcademico().isBlank()) {
            existente.setPeriodoAcademico(request.getPeriodoAcademico().trim());
        }

        if (request.getNotaParcial() != null) {
            existente.setNotaParcial(request.getNotaParcial());
        }

        if (request.getNotaFinal() != null) {
            existente.setNotaFinal(request.getNotaFinal());
        }

        validarNotas(existente.getNotaParcial(), existente.getNotaFinal());

        if (request.getObservacion() != null) {
            existente.setObservacion(resolverObservacion(request.getObservacion(), existente.getNotaFinal()));
        } else if (request.getNotaFinal() != null) {
            existente.setObservacion(resolverObservacion(null, existente.getNotaFinal()));
        }

        if (request.getEstado() != null) {
            existente.setEstado(request.getEstado());
        }

        Calificacion actualizada = repository.save(existente);
        return mapearAResponse(actualizada);
    }

    @Transactional
    public void eliminar(Long id) {
        Calificacion existente = buscarEntidadPorId(id);
        repository.delete(existente);
    }

    private Calificacion buscarEntidadPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CalificacionNotFoundException(id));
    }

    private void validarNotas(Double notaParcial, Double notaFinal) {
        if (notaParcial == null || notaParcial < 0.0 || notaParcial > 10.0) {
            throw new ReglaNegocioException("La nota parcial debe estar entre 0.0 y 10.0");
        }
        if (notaFinal == null || notaFinal < 0.0 || notaFinal > 10.0) {
            throw new ReglaNegocioException("La nota final debe estar entre 0.0 y 10.0");
        }
    }

    private String resolverObservacion(String observacionIngresada, Double notaFinal) {
        if (observacionIngresada != null && !observacionIngresada.isBlank()) {
            return observacionIngresada.trim();
        }
        return notaFinal >= 7.0 ? "Aprobado" : "Reprobado";
    }

    private CalificacionResponse mapearAResponse(Calificacion c) {
        return new CalificacionResponse(
                c.getId(),
                generadorCodigo.generar(c.getId()),
                c.getCodigoActa(),
                c.getEstudianteNombre(),
                c.getAsignatura(),
                c.getPeriodoAcademico(),
                c.getNotaParcial(),
                c.getNotaFinal(),
                c.getObservacion(),
                c.isEstado()
        );
    }
}