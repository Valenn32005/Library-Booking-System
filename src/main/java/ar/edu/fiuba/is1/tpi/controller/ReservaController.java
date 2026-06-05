package ar.edu.fiuba.is1.tpi.controller;

import ar.edu.fiuba.is1.tpi.controller.dto.ReservaRequest;
import ar.edu.fiuba.is1.tpi.controller.dto.ReservaResponse;
import ar.edu.fiuba.is1.tpi.domain.Reserva;
import ar.edu.fiuba.is1.tpi.service.ReservaService;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

  private static final DateTimeFormatter FECHA_FMT =
      DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

  private final ReservaService reservaService;

  public ReservaController(ReservaService reservaService) {
    this.reservaService = reservaService;
  }

  @PostMapping
  public ResponseEntity<?> crearReserva(@RequestBody ReservaRequest request) {
    try {
      Reserva reserva =
          reservaService.crearReserva(
              request.getNombreEstudiante(),
              request.getLegajo(),
              request.getSalaNombre(),
              request.getFecha(),
              request.getHoraInicio(),
              request.getHoraFin());
      return ResponseEntity.status(HttpStatus.CREATED)
          .body(toResponse(reserva));
    } catch (IllegalStateException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }

  @PostMapping("/{codigo}/confirmar")
  public ResponseEntity<?> confirmarReserva(@PathVariable String codigo) {
    try {
      Reserva reserva = reservaService.confirmarReserva(codigo);
      return ResponseEntity.ok(toResponse(reserva));
    } catch (IllegalStateException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
  }

  @DeleteMapping("/{codigo}")
  public ResponseEntity<?> cancelarReserva(@PathVariable String codigo) {
    try {
      Reserva reserva = reservaService.cancelarReserva(codigo);
      return ResponseEntity.ok(toResponse(reserva));
    } catch (IllegalStateException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
  }

  private ReservaResponse toResponse(Reserva reserva) {
    String fechaCancelacion =
        reserva.getFechaCancelacion() != null
            ? reserva.getFechaCancelacion().format(FECHA_FMT)
            : null;
    return new ReservaResponse(
        reserva.getCodigo(),
        reserva.getEstado().name().toLowerCase(Locale.ROOT),
        reserva.getTipoConfirmacion().name().toLowerCase(Locale.ROOT),
        reserva.getEstudiante().getNombre(),
        fechaCancelacion);
  }
}