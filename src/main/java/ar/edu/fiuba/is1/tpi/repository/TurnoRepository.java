package ar.edu.fiuba.is1.tpi.repository;

import ar.edu.fiuba.is1.tpi.domain.Turno;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class TurnoRepository {

  private final List<Turno> store = new ArrayList<>();

  public void guardar(Turno turno) {
    store.add(turno);
  }

  public List<Turno> buscarPorSalaYFecha(String salaId, LocalDate fecha) {
    return store.stream()
        .filter(
            t -> t.getSalaId().equals(salaId) && t.getFechaHoraInicio().toLocalDate().equals(fecha))
        .toList();
  }

  public void limpiar() {
    store.clear();
  }
}
