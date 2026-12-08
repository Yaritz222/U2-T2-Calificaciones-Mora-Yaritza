package ec.edu.uteq.calificaciones.dto;

public class CalificacionResponse {

    private Long id;
    private String codigo;
    private String codigoActa;
    private String estudianteNombre;
    private String asignatura;
    private String periodoAcademico;
    private Double notaParcial;
    private Double notaFinal;
    private String observacion;
    private boolean estado;

    public CalificacionResponse() {
    }

    public CalificacionResponse(Long id, String codigo, String codigoActa, String estudianteNombre,
                                String asignatura, String periodoAcademico, Double notaParcial,
                                Double notaFinal, String observacion, boolean estado) {
        this.id = id;
        this.codigo = codigo;
        this.codigoActa = codigoActa;
        this.estudianteNombre = estudianteNombre;
        this.asignatura = asignatura;
        this.periodoAcademico = periodoAcademico;
        this.notaParcial = notaParcial;
        this.notaFinal = notaFinal;
        this.observacion = observacion;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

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

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}