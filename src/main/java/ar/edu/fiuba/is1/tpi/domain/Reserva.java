package ar.edu.fiuba.is1.tpi.domain;

import java.time.LocalDateTime;

public class Reserva {

  private final String codigo;
  private EstadoReserva estado;
  private final LocalDateTime fechaCreacion;
  private final TipoConfirmacion tipoConfirmacion;
  private LocalDateTime fechaCancelacion;
  private final Estudiante estudiante;
  private final Turno turno;

  public Reserva(
      String codigo, Estudiante estudiante, Turno turno, TipoConfirmacion tipoConfirmacion) {
    this.codigo = codigo;
    this.estudiante = estudiante;
    this.turno = turno;
    this.tipoConfirmacion = tipoConfirmacion;
    this.fechaCreacion = LocalDateTime.now();
    this.estado =
        tipoConfirmacion == TipoConfirmacion.AUTOMATICA
            ? EstadoReserva.CONFIRMADA
            : EstadoReserva.PENDIENTE;
  }

  public void confirmar() {
    if (this.estado != EstadoReserva.PENDIENTE) {
      throw new IllegalStateException("Solo se puede confirmar una reserva pendiente");
    }
    this.estado = EstadoReserva.CONFIRMADA;
  }

  public void cancelar() {
    if (this.estado == EstadoReserva.CANCELADA) {
      throw new IllegalStateException("La reserva ya está cancelada");
    }
    this.estado = EstadoReserva.CANCELADA;
    this.fechaCancelacion = LocalDateTime.now();
    this.turno.liberar();
  }

  public String getCodigo() {
    return codigo;
  }

  public EstadoReserva getEstado() {
    return estado;
  }

  public LocalDateTime getFechaCreacion() {
    return fechaCreacion;
  }

  public TipoConfirmacion getTipoConfirmacion() {
    return tipoConfirmacion;
  }

  public LocalDateTime getFechaCancelacion() {
    return fechaCancelacion;
  }

  public Estudiante getEstudiante() {
    return estudiante;
  }

  public Turno getTurno() {
    return new Turno(turno);
  }
}