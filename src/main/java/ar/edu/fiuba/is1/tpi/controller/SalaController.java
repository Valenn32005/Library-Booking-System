package ar.edu.fiuba.is1.tpi.controller;

import ar.edu.fiuba.is1.tpi.controller.dto.TurnoDisponibleResponse;
import ar.edu.fiuba.is1.tpi.domain.Turno;
import ar.edu.fiuba.is1.tpi.service.SalaService;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/salas")
public class SalaController {

  private static final DateTimeFormatter HORA_FMT = DateTimeFormatter.ofPattern("HH:mm");

  private final SalaService salaService;

  public SalaController(SalaService salaService) {
    this.salaService = salaService;
  }

  // GET /salas/{nombre}/disponibilidad?fecha=dd/MM/yyyy
  @GetMapping("/{nombre}/disponibilidad")
  public ResponseEntity<?> consultarDisponibilidad(
      @PathVariable String nombre, @RequestParam String fecha) {

    try {
      List<Turno> turnos = salaService.consultarDisponibilidad(nombre, fecha);
      List<TurnoDisponibleResponse> response =
          turnos.stream()
              .map(
                  t ->
                      new TurnoDisponibleResponse(
                          t.getFechaHoraInicio().format(HORA_FMT),
                          t.getFechaHoraFin().format(HORA_FMT)))
              .toList();
      return ResponseEntity.ok(response);
    } catch (IllegalArgumentException e) {
      return ResponseEntity.badRequest().body(e.getMessage());
    }
  }
}
