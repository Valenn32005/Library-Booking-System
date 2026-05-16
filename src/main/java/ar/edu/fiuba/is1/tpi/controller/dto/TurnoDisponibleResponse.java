package ar.edu.fiuba.is1.tpi.controller.dto;

public class TurnoDisponibleResponse {
  private final String horaInicio;
  private final String horaFin;

  public TurnoDisponibleResponse(String horaInicio, String horaFin) {
    this.horaInicio = horaInicio;
    this.horaFin = horaFin;
  }

  public String getHoraInicio() {
    return horaInicio;
  }

  public String getHoraFin() {
    return horaFin;
  }
}
