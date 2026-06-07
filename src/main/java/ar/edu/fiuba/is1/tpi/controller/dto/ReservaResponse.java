package ar.edu.fiuba.is1.tpi.controller.dto;

public class ReservaResponse {
  private final String codigo;
  private final String estado;
  private final String tipoConfirmacion;
  private final String nombreEstudiante;
  private final String fechaCancelacion;

  public ReservaResponse(
      String codigo,
      String estado,
      String tipoConfirmacion,
      String nombreEstudiante,
      String fechaCancelacion) {
    this.codigo = codigo;
    this.estado = estado;
    this.tipoConfirmacion = tipoConfirmacion;
    this.nombreEstudiante = nombreEstudiante;
    this.fechaCancelacion = fechaCancelacion;
  }

  public String getCodigo() {
    return codigo;
  }

  public String getEstado() {
    return estado;
  }

  public String getTipoConfirmacion() {
    return tipoConfirmacion;
  }

  public String getNombreEstudiante() {
    return nombreEstudiante;
  }

  public String getFechaCancelacion() {
    return fechaCancelacion;
  }
}
