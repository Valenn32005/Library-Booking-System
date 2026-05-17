package ar.edu.fiuba.is1.tpi.bdd;

import static org.assertj.core.api.Assertions.assertThat;

import ar.edu.fiuba.is1.tpi.domain.*;
import ar.edu.fiuba.is1.tpi.repository.ReservaRepository;
import ar.edu.fiuba.is1.tpi.repository.SalaRepository;
import ar.edu.fiuba.is1.tpi.repository.TurnoRepository;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

public class ReservaSteps {

  private static final DateTimeFormatter FECHA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
  private static final DateTimeFormatter HORA_FMT = DateTimeFormatter.ofPattern("HH:mm");

  @Autowired private SalaRepository salaRepository;
  @Autowired private TurnoRepository turnoRepository;
  @Autowired private ReservaRepository reservaRepository;
  @Autowired private TestRestTemplate restTemplate;

  private ResponseEntity<String> respuesta;
  private Turno ultimoTurnoPreparado;

  @Before("@HU-01")
  public void limpiarHU01() {
    limpiarTodo();
  }

  @Before("@cancelacion-reserva")
  public void limpiarCancelacion() {
    limpiarTodo();
  }

  private void limpiarTodo() {
    reservaRepository.limpiar();
    turnoRepository.limpiar();
    salaRepository.limpiar();
    ultimoTurnoPreparado = null;
  }

  @Dado("que la biblioteca tiene la sala {string} con capacidad {int}")
  public void bibliotecaTieneSalaConCapacidad(String nombre, int capacidad) {
    salaRepository.guardar(new Sala(nombre, capacidad));
  }

  @Dado(
      "que el turno del día {string} de {int}:{int} a {int}:{int} en la sala {string} está"
          + " disponible")
  public void turnoDisponible(
      String fechaStr, int hIni, int mIni, int hFin, int mFin, String salaNombre) {
    ultimoTurnoPreparado =
        crearYGuardarTurno(
            salaNombre,
            fechaStr,
            hIni,
            mIni,
            hFin,
            mFin,
            EstadoTurno.DISPONIBLE,
            TipoConfirmacion.AUTOMATICA);
  }

  @Dado("que el turno tiene confirmación automática")
  public void turnoConfirmacionAutomatica() {}

  @Dado("que el turno requiere validación manual por el personal")
  public void turnoRequiereValidacionManual() {
    if (ultimoTurnoPreparado != null) {
      ultimoTurnoPreparado.setTipoConfirmacion(TipoConfirmacion.MANUAL);
    }
  }

  @Dado(
      "que el turno del día {string} de {int}:{int} a {int}:{int} en la sala {string} ya está"
          + " reservado")
  public void turnoYaReservado(
      String fechaStr, int hIni, int mIni, int hFin, int mFin, String salaNombre) {
    ultimoTurnoPreparado =
        crearYGuardarTurno(
            salaNombre,
            fechaStr,
            hIni,
            mIni,
            hFin,
            mFin,
            EstadoTurno.OCUPADO,
            TipoConfirmacion.AUTOMATICA);
  }

  @Dado("que existe la sala {string} con capacidad {int}")
  public void existeSalaConCapacidad(String nombre, int capacidad) {
    salaRepository.guardar(new Sala(nombre, capacidad));
  }

  @Dado("que existe la sala {word} {word}")
  public void existeSalaSinComillas(String p1, String p2) {
    salaRepository.guardar(new Sala(p1 + " " + p2, 10));
  }

  @Dado("que el estudiante {string} tiene una reserva confirmada con id {string}")
  public void estudianteTieneReservaConfirmada(String nombreEstudiante, String codigoReserva) {}

  @Dado(
      "que la reserva {string} corresponde a la sala {string} el día {string} de {int}:{int} a"
          + " {int}:{int}")
  public void reservaCorrespondeASalaYHorario(
      String codigoReserva,
      String salaNombre,
      String fechaStr,
      int hIni,
      int mIni,
      int hFin,
      int mFin) {
    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    LocalDateTime inicio = LocalDateTime.of(fecha, LocalTime.of(hIni, mIni));
    LocalDateTime fin = LocalDateTime.of(fecha, LocalTime.of(hFin, mFin));
    Turno turno = new Turno(salaNombre, inicio, fin);
    turnoRepository.guardar(turno);
    turno.ocupar();
    Reserva reserva =
        new Reserva(
            codigoReserva,
            new Estudiante("00000", "Juan Pérez"),
            turno,
            TipoConfirmacion.AUTOMATICA);
    reservaRepository.guardar(reserva);
  }

  @Dado(
      "^que la reserva \"([^\"]+)\" corresponde al horario (\\d{1,2}:\\d{2}) a (\\d{1,2}:\\d{2})$")
  public void reservaCorrespondeAlHorario(String codigoReserva, String horaIni, String horaFin) {
    LocalTime ini = LocalTime.parse(horaIni, HORA_FMT);
    LocalTime fin2 = LocalTime.parse(horaFin, HORA_FMT);
    reservaRepository
        .buscarPorCodigo(codigoReserva)
        .ifPresentOrElse(
            r -> {
              /* ya existe */
            },
            () -> {
              LocalDate fecha = LocalDate.parse("27/04/2026", FECHA_FMT);
              Turno turno =
                  new Turno("Sala 1", LocalDateTime.of(fecha, ini), LocalDateTime.of(fecha, fin2));
              turnoRepository.guardar(turno);
              turno.ocupar();
              reservaRepository.guardar(
                  new Reserva(
                      codigoReserva,
                      new Estudiante("00000", "Juan Pérez"),
                      turno,
                      TipoConfirmacion.AUTOMATICA));
            });
  }

  @Dado("que la reserva {string} está en estado {string}")
  public void reservaEnEstado(String codigoReserva, String estadoStr) {
    reservaRepository
        .buscarPorCodigo(codigoReserva)
        .ifPresentOrElse(
            r -> {
              if ("CANCELADA".equalsIgnoreCase(estadoStr)) r.cancelar();
            },
            () -> {
              LocalDate fecha = LocalDate.parse("27/04/2026", FECHA_FMT);
              Turno turno =
                  new Turno(
                      "Sala 1",
                      LocalDateTime.of(fecha, LocalTime.of(14, 0)),
                      LocalDateTime.of(fecha, LocalTime.of(15, 0)));
              turnoRepository.guardar(turno);
              Reserva reserva =
                  new Reserva(
                      codigoReserva,
                      new Estudiante("00000", "Juan Pérez"),
                      turno,
                      TipoConfirmacion.AUTOMATICA);
              reservaRepository.guardar(reserva);
              if ("CANCELADA".equalsIgnoreCase(estadoStr)) reserva.cancelar();
            });
  }

  @Dado(
      "que existe una reserva {string} confirmada en la sala {string} el día {string} de"
          + " {int}:{int} a {int}:{int}")
  public void existeReservaConfirmada(
      String codigoReserva,
      String salaNombre,
      String fechaStr,
      int hIni,
      int mIni,
      int hFin,
      int mFin) {
    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    LocalDateTime inicio = LocalDateTime.of(fecha, LocalTime.of(hIni, mIni));
    LocalDateTime fin = LocalDateTime.of(fecha, LocalTime.of(hFin, mFin));
    Turno turno = new Turno(salaNombre, inicio, fin);
    turnoRepository.guardar(turno);
    turno.ocupar();
    Reserva reserva =
        new Reserva(
            codigoReserva,
            new Estudiante("00000", "Juan Pérez"),
            turno,
            TipoConfirmacion.AUTOMATICA);
    reservaRepository.guardar(reserva);
  }

  @Dado("que la reserva {string} fue cancelada previamente")
  public void reservaFueCanceladaPreviamente(String codigoReserva) {
    reservaRepository.buscarPorCodigo(codigoReserva).ifPresent(Reserva::cancelar);
  }

  @Cuando("el estudiante {string} con legajo {string} solicita reservar ese turno")
  public void solicitarReserva(String nombre, String legajo) {
    enviarReserva(nombre, legajo);
  }

  @Cuando("el estudiante {string} con legajo {string} intenta reservar ese turno")
  public void intentarReserva(String nombre, String legajo) {
    enviarReserva(nombre, legajo);
  }

  @Cuando("el estudiante {string} cancela la reserva {string}")
  public void cancelarReserva(String estudiante, String codigoReserva) {
    respuesta =
        restTemplate.exchange("/reservas/" + codigoReserva, HttpMethod.DELETE, null, String.class);
  }

  @Entonces("se crea una reserva para el estudiante {string}")
  public void reservaCreadaParaEstudiante(String nombre) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(201);
    assertThat(respuesta.getBody()).contains(nombre);
  }

  @Entonces("la reserva queda con estos datos:")
  public void reservaQuedaConEstosDatos(DataTable tabla) {
    String body = respuesta.getBody();
    for (Map<String, String> fila : tabla.asMaps()) {
      assertThat(body).containsIgnoringCase(fila.get("valor"));
    }
  }

  @Entonces("se rechaza la reserva")
  public void rechazarReserva() {
    assertThat(respuesta.getStatusCode().value()).isIn(400, 409);
  }

  @Entonces("se informa que el turno no está disponible")
  public void informarTurnoNoDisponible() {
    assertThat(respuesta.getBody()).containsIgnoringCase("disponible");
  }

  @Entonces("la reserva {string} queda en estado {string}")
  public void reservaQuedaEnEstado(String codigo, String estadoEsperado) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    assertThat(respuesta.getBody()).containsIgnoringCase(estadoEsperado);
  }

  @Entonces("la sala {string} queda disponible para el horario {string} el día {string}")
  public void salaDisponibleParaHorario(String sala, String horario, String fecha) {
    LocalDate fechaLocal = LocalDate.parse(fecha, FECHA_FMT);
    String horaInicio = horario.split(" a ")[0].trim();
    LocalTime inicio = LocalTime.parse(horaInicio, HORA_FMT);
    boolean liberado =
        turnoRepository.buscarPorSalaYFecha(sala, fechaLocal).stream()
            .anyMatch(
                t -> t.getFechaHoraInicio().toLocalTime().equals(inicio) && t.estaDisponible());
    assertThat(liberado).isTrue();
  }

  @Entonces("se rechaza la operación por reserva inexistente")
  public void rechazarOperacionReservaInexistente() {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(404);
  }

  @Entonces("se rechaza la operación porque la reserva ya está cancelada")
  public void rechazarOperacionYaCancelada() {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(409);
  }

  private Turno crearYGuardarTurno(
      String salaNombre,
      String fechaStr,
      int hIni,
      int mIni,
      int hFin,
      int mFin,
      EstadoTurno estado,
      TipoConfirmacion tipo) {
    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    LocalDateTime inicio = LocalDateTime.of(fecha, LocalTime.of(hIni, mIni));
    LocalDateTime fin = LocalDateTime.of(fecha, LocalTime.of(hFin, mFin));
    Turno turno = new Turno(salaNombre, inicio, fin);
    turno.setEstado(estado);
    turno.setTipoConfirmacion(tipo);
    turnoRepository.guardar(turno);
    return turno;
  }

  private void enviarReserva(String nombre, String legajo) {
    if (ultimoTurnoPreparado == null) return;
    Turno t = ultimoTurnoPreparado;
    String body =
        String.format(
            "{\"nombreEstudiante\":\"%s\",\"legajo\":\"%s\","
                + "\"salaNombre\":\"%s\",\"fecha\":\"%s\","
                + "\"horaInicio\":\"%s\",\"horaFin\":\"%s\"}",
            nombre,
            legajo,
            t.getSalaId(),
            t.getFechaHoraInicio().format(FECHA_FMT),
            t.getFechaHoraInicio().format(HORA_FMT),
            t.getFechaHoraFin().format(HORA_FMT));
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    respuesta =
        restTemplate.postForEntity("/reservas", new HttpEntity<>(body, headers), String.class);
  }
}
