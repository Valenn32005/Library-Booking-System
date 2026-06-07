package ar.edu.fiuba.is1.tpi.service;

import ar.edu.fiuba.is1.tpi.domain.Estudiante;
import ar.edu.fiuba.is1.tpi.domain.Reserva;
import ar.edu.fiuba.is1.tpi.domain.Turno;
import ar.edu.fiuba.is1.tpi.repository.ReservaRepository;
import ar.edu.fiuba.is1.tpi.repository.TurnoRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import org.springframework.stereotype.Service;

@Service
public class ReservaService {

  private static final DateTimeFormatter FECHA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DateTimeFormatter HORA_FMT = DateTimeFormatter.ofPattern("HH:mm");

  private final ReservaRepository reservaRepository;
  private final TurnoRepository turnoRepository;

  public ReservaService(ReservaRepository reservaRepository, TurnoRepository turnoRepository) {
    this.reservaRepository = reservaRepository;
    this.turnoRepository = turnoRepository;
  }

  public Reserva crearReserva(
      String nombreEstudiante,
      String legajo,
      String salaNombre,
      String fechaStr,
      String horaInicioStr,
      String horaFinStr) {

    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    LocalDateTime inicio = LocalDateTime.of(fecha, LocalTime.parse(horaInicioStr, HORA_FMT));
    LocalDateTime fin = LocalDateTime.of(fecha, LocalTime.parse(horaFinStr, HORA_FMT));

    Turno turno =
        turnoRepository.buscarPorSalaYFecha(salaNombre, fecha).stream()
            .filter(t -> t.getFechaHoraInicio().equals(inicio) && t.getFechaHoraFin().equals(fin))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Turno no encontrado"));

    if (!turno.estaDisponible()) {
      throw new IllegalStateException("El turno no está disponible");
    }

    turno.ocupar();

    String codigo =
        "RES-"
            + fecha.format(DateTimeFormatter.ofPattern("yyyyMMdd"))
            + "-"
            + horaInicioStr.replace(":", "");

    Estudiante estudiante = new Estudiante(legajo, nombreEstudiante);
    Reserva reserva = new Reserva(codigo, estudiante, turno, turno.getTipoConfirmacion());
    reservaRepository.guardar(reserva);
    return reserva;
  }

  public Reserva cancelarReserva(String codigo) {
    Reserva reserva =
        reservaRepository
            .buscarPorCodigo(codigo)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada: " + codigo));
    reserva.cancelar();
    liberarTurno(reserva);
    return reserva;
  }

  public Reserva confirmarReserva(String codigo) {
    Reserva reserva =
        reservaRepository
            .buscarPorCodigo(codigo)
            .orElseThrow(() -> new IllegalArgumentException("Reserva no encontrada: " + codigo));
    reserva.confirmar();
    return reserva;
  }

  public void guardarReserva(Reserva reserva) {
    reservaRepository.guardar(reserva);
  }

  public void limpiar() {
    reservaRepository.limpiar();
    turnoRepository.limpiar();
  }

  private void liberarTurno(Reserva reserva) {
    Turno snapshot = reserva.getTurno();
    turnoRepository
        .buscarPorSalaYFecha(snapshot.getSalaId(), snapshot.getFechaHoraInicio().toLocalDate())
        .stream()
        .filter(t -> t.getFechaHoraInicio().equals(snapshot.getFechaHoraInicio()))
        .findFirst()
        .ifPresent(Turno::liberar);
  }
}
