package ar.edu.fiuba.is1.tpi.controller;

import ar.edu.fiuba.is1.tpi.controller.dto.ReservaRequest;
import ar.edu.fiuba.is1.tpi.controller.dto.ReservaResponse;
import ar.edu.fiuba.is1.tpi.domain.Reserva;
import ar.edu.fiuba.is1.tpi.service.ReservaService;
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

  private final ReservaService reservaService;

  public ReservaController(ReservaService reservaService) {
    this.reservaService = reservaService;
  }

  // POST /reservas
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
          .body(
              new ReservaResponse(
                  reserva.getCodigo(),
                  reserva.getEstado().name().toLowerCase(),
                  reserva.getTipoConfirmacion().name().toLowerCase(),
                  reserva.getEstudiante().getNombre()));

    } catch (IllegalStateException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }

  // DELETE /reservas/{codigo}
  @DeleteMapping("/{codigo}")
  public ResponseEntity<?> cancelarReserva(@PathVariable String codigo) {
    try {
      Reserva reserva = reservaService.cancelarReserva(codigo);
      return ResponseEntity.ok(
          new ReservaResponse(
              reserva.getCodigo(),
              reserva.getEstado().name().toLowerCase(),
              reserva.getTipoConfirmacion().name().toLowerCase(),
              reserva.getEstudiante().getNombre()));

    } catch (IllegalStateException e) {
      return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
    } catch (IllegalArgumentException e) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
  }
}
