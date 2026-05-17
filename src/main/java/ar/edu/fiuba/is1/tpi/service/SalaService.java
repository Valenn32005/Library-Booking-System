package ar.edu.fiuba.is1.tpi.service;

import ar.edu.fiuba.is1.tpi.domain.Sala;
import ar.edu.fiuba.is1.tpi.domain.Turno;
import ar.edu.fiuba.is1.tpi.repository.SalaRepository;
import ar.edu.fiuba.is1.tpi.repository.TurnoRepository;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SalaService {

  private static final DateTimeFormatter FECHA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

  private final SalaRepository salaRepository;
  private final TurnoRepository turnoRepository;

  public SalaService(SalaRepository salaRepository, TurnoRepository turnoRepository) {
    this.salaRepository = salaRepository;
    this.turnoRepository = turnoRepository;
  }

  public List<Turno> consultarDisponibilidad(String salaNombre, String fechaStr) {
    LocalDate fecha;
    try {
      fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    } catch (DateTimeParseException e) {
      throw new IllegalArgumentException("Fecha inválida: " + fechaStr);
    }

    salaRepository
        .buscarPorNombre(salaNombre)
        .orElseThrow(() -> new IllegalArgumentException("Sala no encontrada: " + salaNombre));

    return turnoRepository.buscarPorSalaYFecha(salaNombre, fecha).stream()
        .filter(Turno::estaDisponible)
        .toList();
  }

  public void guardarSala(Sala sala) {
    salaRepository.guardar(sala);
  }

  public void guardarTurno(Turno turno) {
    turnoRepository.guardar(turno);
  }

  public void limpiar() {
    salaRepository.limpiar();
    turnoRepository.limpiar();
  }
}
