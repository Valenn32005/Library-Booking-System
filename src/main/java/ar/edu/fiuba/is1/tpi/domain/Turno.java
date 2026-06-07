package ar.edu.fiuba.is1.tpi.domain;

import java.time.LocalDateTime;

public class Turno {

  private final String salaId;
  private final LocalDateTime fechaHoraInicio;
  private final LocalDateTime fechaHoraFin;
  private EstadoTurno estado;
  private TipoConfirmacion tipoConfirmacion;

  public Turno(String salaId, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin) {
    this.salaId = salaId;
    this.fechaHoraInicio = fechaHoraInicio;
    this.fechaHoraFin = fechaHoraFin;
    this.estado = EstadoTurno.DISPONIBLE;
    this.tipoConfirmacion = TipoConfirmacion.AUTOMATICA;
  }

  public Turno(Turno otro) {
    this.salaId = otro.salaId;
    this.fechaHoraInicio = otro.fechaHoraInicio;
    this.fechaHoraFin = otro.fechaHoraFin;
    this.estado = otro.estado;
    this.tipoConfirmacion = otro.tipoConfirmacion;
  }

  public boolean estaDisponible() {
    return estado == EstadoTurno.DISPONIBLE;
  }

  public void ocupar() {
    this.estado = EstadoTurno.OCUPADO;
  }

  public void liberar() {
    this.estado = EstadoTurno.DISPONIBLE;
  }

  public String getSalaId() {
    return salaId;
  }

  public LocalDateTime getFechaHoraInicio() {
    return fechaHoraInicio;
  }

  public LocalDateTime getFechaHoraFin() {
    return fechaHoraFin;
  }

  public EstadoTurno getEstado() {
    return estado;
  }

  public TipoConfirmacion getTipoConfirmacion() {
    return tipoConfirmacion;
  }

  public void setTipoConfirmacion(TipoConfirmacion tipoConfirmacion) {
    this.tipoConfirmacion = tipoConfirmacion;
  }

  public void setEstado(EstadoTurno estado) {
    this.estado = estado;
  }
}
