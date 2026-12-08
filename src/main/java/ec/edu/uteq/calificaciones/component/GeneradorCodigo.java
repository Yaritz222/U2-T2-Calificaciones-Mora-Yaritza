package ec.edu.uteq.calificaciones.component;

import org.springframework.stereotype.Component;

@Component
public class GeneradorCodigo {

    public String generar(Long id) {
        return String.format("CAL-%04d", id);
    }
}