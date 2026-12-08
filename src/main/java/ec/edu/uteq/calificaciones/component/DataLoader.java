package ec.edu.uteq.calificaciones.component;

import ec.edu.uteq.calificaciones.model.Calificacion;
import ec.edu.uteq.calificaciones.repository.CalificacionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {

    private final CalificacionRepository repository;

    public DataLoader(CalificacionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            List<Calificacion> registrosIniciales = List.of(
                    crear("ACTA-2026-001", "Maria Fernanda Zambrano", "Desarrollo Web Avanzado", "2026-1", 8.5, 9.0, "Aprobado", true),
                    crear("ACTA-2026-002", "Carlos Andres Mendoza", "Base de Datos II", "2026-1", 5.5, 6.0, "Reprobado", true),
                    crear("ACTA-2026-003", "Ana Lucia Paredes", "Ingenieria de Software", "2026-1", 9.0, 9.5, "Aprobado", true),
                    crear("ACTA-2026-004", "Jose Luis Vera", "Desarrollo Web Avanzado", "2026-1", 7.0, 7.5, "Aprobado", true),
                    crear("ACTA-2026-005", "Gabriela Sofia Torres", "Redes de Computadoras", "2026-1", 8.0, 8.2, "Aprobado", true),
                    crear("ACTA-2026-006", "Diego Armando Cevallos", "Base de Datos II", "2026-1", 4.5, 5.0, "Reprobado", false),
                    crear("ACTA-2026-007", "Valeria Estefania Ruiz", "Arquitectura de Software", "2026-1", 9.2, 9.4, "Aprobado", true),
                    crear("ACTA-2026-008", "Kevin Javier Morales", "Ingenieria de Software", "2026-1", 6.5, 6.8, "Reprobado", true),
                    crear("ACTA-2026-009", "Daniela Beatriz Castro", "Desarrollo Web Avanzado", "2026-1", 8.8, 9.1, "Aprobado", true),
                    crear("ACTA-2026-010", "Luis Fernando Ortiz", "Redes de Computadoras", "2026-1", 7.4, 7.8, "Aprobado", false)
            );
            repository.saveAll(registrosIniciales);
        }
    }

    private Calificacion crear(String acta, String estudiante, String asignatura, String periodo,
                               double parcial, double finalNota, String obs, boolean estado) {
        Calificacion c = new Calificacion();
        c.setCodigoActa(acta);
        c.setEstudianteNombre(estudiante);
        c.setAsignatura(asignatura);
        c.setPeriodoAcademico(periodo);
        c.setNotaParcial(parcial);
        c.setNotaFinal(finalNota);
        c.setObservacion(obs);
        c.setEstado(estado);
        return c;
    }
}