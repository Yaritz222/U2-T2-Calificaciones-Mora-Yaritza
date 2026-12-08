package ec.edu.uteq.calificaciones.dto;

import jakarta.validation.constraints.*;

public class CalificacionRequest {

    @NotBlank(message = "El codigo de acta es obligatorio")
    @Size(max = 20, message = "El codigo de acta no puede superar los 20 caracteres")
    private String codigoActa;

    @NotBlank(message = "El nombre del estudiante es obligatorio")
    @Size(min = 3, max = 120, message = "El nombre del estudiante debe tener entre 3 y 120 caracteres")
    private String estudianteNombre;

    @NotBlank(message = "La asignatura es obligatoria")
    @Size(max = 100, message = "La asignatura no puede superar los 100 caracteres")
    private String asignatura;

    @NotBlank(message = "El periodo academico es obligatorio")
    @Size(max = 30, message = "El periodo academico no puede superar los 30 caracteres")
    private String periodoAcademico;

    @NotNull(message = "La nota parcial es obligatoria")
    @DecimalMin(value = "0.0", message = "La nota parcial no puede ser menor a 0.0")
    @DecimalMax(value = "10.0", message = "La nota parcial no puede ser mayor a 10.0")
    private Double notaParcial;

    @NotNull(message = "La nota final es obligatoria")
    @DecimalMin(value = "0.0", message = "La nota final no puede ser menor a 0.0")
    @DecimalMax(value = "10.0", message = "La nota final no puede ser mayor a 10.0")
    private Double notaFinal;

    @Size(max = 150, message = "La observacion no puede superar los 150 caracteres")
    private String observacion;

    private Boolean estado = true;

    public String getCodigoActa() {
        return codigoActa;
    }

    public void setCodigoActa(String codigoActa) {
        this.codigoActa = codigoActa;
    }

    public String getEstudianteNombre() {
        return estudianteNombre;
    }

    public void setEstudianteNombre(String estudianteNombre) {
        this.estudianteNombre = estudianteNombre;
    }

    public String getAsignatura() {
        return asignatura;
    }

    public void setAsignatura(String asignatura) {
        this.asignatura = asignatura;
    }

    public String getPeriodoAcademico() {
        return periodoAcademico;
    }

    public void setPeriodoAcademico(String periodoAcademico) {
        this.periodoAcademico = periodoAcademico;
    }

    public Double getNotaParcial() {
        return notaParcial;
    }

    public void setNotaParcial(Double notaParcial) {
        this.notaParcial = notaParcial;
    }

    public Double getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(Double notaFinal) {
        this.notaFinal = notaFinal;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}