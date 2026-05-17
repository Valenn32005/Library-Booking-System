package ar.edu.fiuba.is1.tpi.repository;

import ar.edu.fiuba.is1.tpi.domain.Sala;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class SalaRepository {

  private final Map<String, Sala> store = new HashMap<>();

  public void guardar(Sala sala) {
    store.put(sala.getNombre(), sala);
  }

  public Optional<Sala> buscarPorNombre(String nombre) {
    return Optional.ofNullable(store.get(nombre));
  }

  public void limpiar() {
    store.clear();
  }
}
