package ar.edu.fiuba.is1.tpi.bdd;

import static org.assertj.core.api.Assertions.assertThat;

import ar.edu.fiuba.is1.tpi.domain.EstadoTurno;
import ar.edu.fiuba.is1.tpi.domain.Sala;
import ar.edu.fiuba.is1.tpi.domain.Turno;
import ar.edu.fiuba.is1.tpi.repository.SalaRepository;
import ar.edu.fiuba.is1.tpi.repository.TurnoRepository;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

public class SalaSteps {

  private static final DateTimeFormatter FECHA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DateTimeFormatter HORA_FMT = DateTimeFormatter.ofPattern("HH:mm");

  @Autowired private SalaRepository salaRepository = null;
  @Autowired private TurnoRepository turnoRepository = null;
  @Autowired private TestRestTemplate restTemplate = null;

  private ResponseEntity<String> respuesta;

  @Before("@disponibilidad-salas")
  public void limpiar() {
    turnoRepository.limpiar();
    salaRepository.limpiar();
  }

  @Dado("que la biblioteca tiene la sala {string}")
  public void bibliotecaTieneSala(String nombre) {
    salaRepository.guardar(new Sala(nombre, 10));
  }

  @Dado("^que la sala \"?([^\"]+)\"? tiene los siguientes horarios el día \"?([^\"]+)\"?:$")
  public void salaTieneHorarios(String salaNombre, String fechaStr, DataTable tabla) {
    if (!salaRepository.buscarPorNombre(salaNombre).isPresent()) {
      salaRepository.guardar(new Sala(salaNombre, 10));
    }
    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    for (Map<String, String> fila : tabla.asMaps()) {
      LocalDateTime inicio =
          LocalDateTime.of(fecha, LocalTime.parse(fila.get("horaInicio"), HORA_FMT));
      LocalDateTime fin = LocalDateTime.of(fecha, LocalTime.parse(fila.get("horaFin"), HORA_FMT));
      Turno turno = new Turno(salaNombre, inicio, fin);
      if ("ocupado".equalsIgnoreCase(fila.get("estado"))) {
        turno.setEstado(EstadoTurno.OCUPADO);
      }
      turnoRepository.guardar(turno);
    }
  }

  @Dado("que la sala {string} tiene todos sus horarios ocupados el día {string}")
  public void salaOcupada(String salaNombre, String fechaStr) {
    salaRepository.guardar(new Sala(salaNombre, 5));
    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    for (int h = 9; h < 12; h++) {
      Turno turno =
          new Turno(
              salaNombre,
              LocalDateTime.of(fecha, LocalTime.of(h, 0)),
              LocalDateTime.of(fecha, LocalTime.of(h + 1, 0)));
      turno.setEstado(EstadoTurno.OCUPADO);
      turnoRepository.guardar(turno);
    }
  }

  @Cuando(
      "^el estudiante \"([^\"]+)\" consulta la disponibilidad de la sala \"?([^\"]+)\"? para el día"
          + " \"?([^\"]+)\"?$")
  public void consultarDisponibilidad(String estudiante, String salaNombre, String fechaStr) {
    respuesta =
        restTemplate.getForEntity(
            "/salas/" + salaNombre + "/disponibilidad?fecha=" + fechaStr, String.class);
  }

  @Entonces("se presentan los siguientes horarios disponibles de la sala:")
  public void verificarHorariosDisponibles(DataTable tabla) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    String body = respuesta.getBody();
    for (Map<String, String> fila : tabla.asMaps()) {
      assertThat(body).contains(fila.get("horaInicio"));
      assertThat(body).contains(fila.get("horaFin"));
    }
  }

  @Entonces("no se presentan horarios disponibles")
  public void sinHorariosDisponibles() {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    assertThat(respuesta.getBody()).isEqualTo("[]");
  }

  @Entonces("la consulta es rechazada por fecha inválida")
  public void consultaRechazadaFechaInvalida() {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(400);
  }
}
