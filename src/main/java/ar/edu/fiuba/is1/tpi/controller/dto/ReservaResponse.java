package ar.edu.fiuba.is1.tpi.controller.dto;

public class ReservaResponse {
  private final String codigo;
  private final String estado;
  private final String tipoConfirmacion;
  private final String nombreEstudiante;

  public ReservaResponse(
      String codigo, String estado, String tipoConfirmacion, String nombreEstudiante) {
    this.codigo = codigo;
    this.estado = estado;
    this.tipoConfirmacion = tipoConfirmacion;
    this.nombreEstudiante = nombreEstudiante;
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
}
