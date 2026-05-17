package ar.edu.fiuba.is1.tpi.repository;

import ar.edu.fiuba.is1.tpi.domain.Reserva;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class ReservaRepository {

  private final Map<String, Reserva> store = new HashMap<>();

  public void guardar(Reserva reserva) {
    store.put(reserva.getCodigo(), reserva);
  }

  public Optional<Reserva> buscarPorCodigo(String codigo) {
    return Optional.ofNullable(store.get(codigo));
  }

  public void limpiar() {
    store.clear();
  }
}
