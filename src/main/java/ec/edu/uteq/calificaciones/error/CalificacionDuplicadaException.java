package ec.edu.uteq.calificaciones.error;

public class CalificacionDuplicadaException extends RuntimeException {
    public CalificacionDuplicadaException(String codigoActa) {
        super("Ya existe una calificacion registrada con el codigo de acta: " + codigoActa);
    }
}