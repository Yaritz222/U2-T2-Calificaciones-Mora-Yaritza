package ec.edu.uteq.calificaciones.error;

public class CalificacionNotFoundException extends RuntimeException {
    public CalificacionNotFoundException(Long id) {
        super("No existe una calificacion registrada con el ID: " + id);
    }

    public CalificacionNotFoundException(String mensaje) {
        super(mensaje);
    }
}