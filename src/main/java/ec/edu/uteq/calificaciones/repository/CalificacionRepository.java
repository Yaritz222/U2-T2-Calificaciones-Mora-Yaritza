package ec.edu.uteq.calificaciones.repository;

import ec.edu.uteq.calificaciones.model.Calificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CalificacionRepository extends JpaRepository<Calificacion, Long> {

    boolean existsByCodigoActa(String codigoActa);

    boolean existsByCodigoActaAndIdNot(String codigoActa, Long id);

    Optional<Calificacion> findByCodigoActa(String codigoActa);

    List<Calificacion> findByEstado(boolean estado);

    List<Calificacion> findByAsignaturaContainingIgnoreCase(String asignatura);

    List<Calificacion> findByEstudianteNombreContainingIgnoreCase(String estudianteNombre);

    List<Calificacion> findByPeriodoAcademicoIgnoreCase(String periodoAcademico);
}