package ar.edu.fiuba.is1.tpi.controller.dto;

public class ReservaRequest {
  private String nombreEstudiante;
  private String legajo;
  private String fecha;
  private String horaInicio;
  private String horaFin;
  private String salaNombre;

  public String getNombreEstudiante() {
    return nombreEstudiante;
  }

  public void setNombreEstudiante(String nombreEstudiante) {
    this.nombreEstudiante = nombreEstudiante;
  }

  public String getLegajo() {
    return legajo;
  }

  public void setLegajo(String legajo) {
    this.legajo = legajo;
  }

  public String getFecha() {
    return fecha;
  }

  public void setFecha(String fecha) {
    this.fecha = fecha;
  }

  public String getHoraInicio() {
    return horaInicio;
  }

  public void setHoraInicio(String horaInicio) {
    this.horaInicio = horaInicio;
  }

  public String getHoraFin() {
    return horaFin;
  }

  public void setHoraFin(String horaFin) {
    this.horaFin = horaFin;
  }

  public String getSalaNombre() {
    return salaNombre;
  }

  public void setSalaNombre(String salaNombre) {
    this.salaNombre = salaNombre;
  }
}
