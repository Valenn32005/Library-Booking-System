package ar.edu.fiuba.is1.tpi.bdd;

import static org.assertj.core.api.Assertions.assertThat;

import ar.edu.fiuba.is1.tpi.domain.EstadoReserva;
import ar.edu.fiuba.is1.tpi.domain.EstadoTurno;
import ar.edu.fiuba.is1.tpi.domain.Estudiante;
import ar.edu.fiuba.is1.tpi.domain.Reserva;
import ar.edu.fiuba.is1.tpi.domain.Sala;
import ar.edu.fiuba.is1.tpi.domain.TipoConfirmacion;
import ar.edu.fiuba.is1.tpi.domain.Turno;
import ar.edu.fiuba.is1.tpi.repository.ReservaRepository;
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
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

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

  @Before("@HU-04")
  public void limpiarHU04() {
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
  public void turnoConfirmacionAutomatica() {
    assertThat(ultimoTurnoPreparado).isNotNull();
    assertThat(ultimoTurnoPreparado.getTipoConfirmacion()).isEqualTo(TipoConfirmacion.AUTOMATICA);
  }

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
  public void estudianteTieneReservaConfirmada(String nombreEstudiante, String codigoReserva) {
    LocalDate fecha = LocalDate.parse("27/04/2026", FECHA_FMT);
    Turno turno =
        new Turno(
            "Sala 1",
            LocalDateTime.of(fecha, LocalTime.of(14, 0)),
            LocalDateTime.of(fecha, LocalTime.of(15, 0)));
    turnoRepository.guardar(turno);
    turno.ocupar();
    // AUTOMATICA → nace CONFIRMADA, alineado con "reserva confirmada" del feature
    reservaRepository.guardar(
        new Reserva(
            codigoReserva,
            new Estudiante("00000", nombreEstudiante),
            turno,
            TipoConfirmacion.AUTOMATICA));
  }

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
      "^que la reserva \\\"([^\\\"]+)\\\" corresponde al horario (\\d{1,2}:\\d{2}) a (\\d{1,2}:\\d{2})$")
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
                  new Turno(
                      "Sala 1", LocalDateTime.of(fecha, ini), LocalDateTime.of(fecha, fin2));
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
              if ("CANCELADA".equalsIgnoreCase(estadoStr)) {
                r.cancelar();
              } else if ("CONFIRMADA".equalsIgnoreCase(estadoStr)) {
                // Si nació PENDIENTE (MANUAL), la confirmamos para alinear con el feature
                if (r.getEstado() == EstadoReserva.PENDIENTE) {
                  r.confirmar();
                }
              }
            },
            () -> {
              LocalDate fecha = LocalDate.parse("27/04/2026", FECHA_FMT);
              Turno turno =
                  new Turno(
                      "Sala 1",
                      LocalDateTime.of(fecha, LocalTime.of(14, 0)),
                      LocalDateTime.of(fecha, LocalTime.of(15, 0)));
              turnoRepository.guardar(turno);
              // AUTOMATICA → nace CONFIRMADA por defecto
              Reserva reserva =
                  new Reserva(
                      codigoReserva,
                      new Estudiante("00000", "Juan Pérez"),
                      turno,
                      TipoConfirmacion.AUTOMATICA);
              reservaRepository.guardar(reserva);
              if ("CANCELADA".equalsIgnoreCase(estadoStr)) {
                reserva.cancelar();
              }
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

  // ── HU-04 ──────────────────────────────────────────────────────────────────

  @Dado("que existe un turno el día {string} de {int}:{int} a {int}:{int} en la sala {string}")
  public void existeTurnoEnSala(
      String fechaStr, int hIni, int mIni, int hFin, int mFin, String salaNombre) {
    if (!salaRepository.buscarPorNombre(salaNombre).isPresent()) {
      salaRepository.guardar(new Sala(salaNombre, 10));
    }
    ultimoTurnoPreparado =
        crearYGuardarTurno(
            salaNombre,
            fechaStr,
            hIni,
            mIni,
            hFin,
            mFin,
            EstadoTurno.DISPONIBLE,
            TipoConfirmacion.MANUAL);
  }

  @Dado("que no existe una reserva asociada a ese turno")
  public void noExisteReservaAsociadaAEseTurno() {
    assertThat(ultimoTurnoPreparado).isNotNull();
    assertThat(ultimoTurnoPreparado.estaDisponible()).isTrue();
  }

  @Dado("que ya existe una reserva asociada a ese turno")
  public void yaExisteReservaAsociadaAEseTurno() {
    assertThat(ultimoTurnoPreparado).isNotNull();
    ultimoTurnoPreparado.ocupar();
    reservaRepository.guardar(
        new Reserva(
            "RES-EXISTENTE",
            new Estudiante("99999", "Estudiante Existente"),
            ultimoTurnoPreparado,
            TipoConfirmacion.MANUAL));
  }

  @Dado("que existe una reserva {string} para el estudiante {string}")
  public void existeReservaParaEstudiante(String codigoReserva, String nombreEstudiante) {
    LocalDate fecha = LocalDate.parse("27/04/2026", FECHA_FMT);
    Turno turno =
        new Turno(
            "Sala 1",
            LocalDateTime.of(fecha, LocalTime.of(10, 0)),
            LocalDateTime.of(fecha, LocalTime.of(11, 0)));
    turnoRepository.guardar(turno);
    turno.ocupar();
    // AUTOMATICA → nace CONFIRMADA, alineado con "está en estado confirmada" del feature HU-04
    reservaRepository.guardar(
        new Reserva(
            codigoReserva,
            new Estudiante("00000", nombreEstudiante),
            turno,
            TipoConfirmacion.AUTOMATICA));
  }

  @Cuando("el personal {string} registra una reserva para el estudiante {string}")
  public void personalRegistraReserva(String personal, String nombreEstudiante) {
    assertThat(ultimoTurnoPreparado).isNotNull();
    Turno t = ultimoTurnoPreparado;
    String body =
        String.format(
            "{\"nombreEstudiante\":\"%s\",\"legajo\":\"%s\","
                + "\"salaNombre\":\"%s\",\"fecha\":\"%s\","
                + "\"horaInicio\":\"%s\",\"horaFin\":\"%s\"}",
            nombreEstudiante,
            "11111",
            t.getSalaId(),
            t.getFechaHoraInicio().format(FECHA_FMT),
            t.getFechaHoraInicio().format(HORA_FMT),
            t.getFechaHoraFin().format(HORA_FMT));
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    respuesta = restTemplate.postForEntity("/reservas", new HttpEntity<>(body, headers), String.class);
  }

  @Cuando("el personal {string} registra la cancelación de la reserva")
  public void personalRegistraCancelacion(String personal) {
    reservaRepository.buscarPorCodigo("RES-20260427-1000").ifPresent(r -> {
      respuesta = restTemplate.exchange(
          "/reservas/RES-20260427-1000", HttpMethod.DELETE, null, String.class);
    });
  }

  @Cuando("el personal {string} intenta registrar una reserva para el estudiante {string}")
  public void personalIntentaRegistrarReserva(String personal, String nombreEstudiante) {
    personalRegistraReserva(personal, nombreEstudiante);
  }

  @Entonces("se crea la reserva para {string}")
  public void reservaCreadaPara(String nombre) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(201);
    assertThat(respuesta.getBody()).containsIgnoringCase(nombre);
  }

  @Entonces("la reserva {string} cambia a estado {string}")
  public void reservaCambiaAEstado(String codigo, String estadoEsperado) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    assertThat(respuesta.getBody()).containsIgnoringCase(estadoEsperado);
  }

  @Entonces("se rechaza la operación")
  public void rechazarOperacion() {
    assertThat(respuesta.getStatusCode().value()).isIn(400, 409);
  }

  @Entonces("se informa un conflicto de disponibilidad")
  public void informarConflictoDisponibilidad() {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(409);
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

  // ── Ejercicio 04 - Flujo end-to-end ───────────────────────────────────────

  @Before("@verificacion-funcional")
  public void limpiarFlujo04() {
    limpiarTodo();
  }

  @Dado("que la sala {string} tiene los siguientes turnos disponibles el día {string}:")
  public void salaConTurnosDisponibles(String salaNombre, String fechaStr, DataTable tabla) {
    if (!salaRepository.buscarPorNombre(salaNombre).isPresent()) {
      salaRepository.guardar(new Sala(salaNombre, 20));
    }
    LocalDate fecha = LocalDate.parse(fechaStr, FECHA_FMT);
    for (Map<String, String> fila : tabla.asMaps()) {
      LocalDateTime inicio =
          LocalDateTime.of(fecha, LocalTime.parse(fila.get("horaInicio"), HORA_FMT));
      LocalDateTime fin =
          LocalDateTime.of(fecha, LocalTime.parse(fila.get("horaFin"), HORA_FMT));
      Turno turno = new Turno(salaNombre, inicio, fin);
      if ("ocupado".equalsIgnoreCase(fila.get("estado"))) {
        turno.setEstado(EstadoTurno.OCUPADO);
      }
      turnoRepository.guardar(turno);
    }
  }

  @Cuando("consulto la disponibilidad de la sala {string} para el día {string}")
  public void consultarDisponibilidadFlujo(String salaNombre, String fechaStr) {
    respuesta =
        restTemplate.getForEntity(
            "/salas/" + salaNombre + "/disponibilidad?fecha=" + fechaStr, String.class);
  }

  @Entonces("se presentan {int} turnos disponibles")
  public void sePresentanNTurnosDisponibles(int cantidad) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    long count = respuesta.getBody().chars().filter(c -> c == '{').count();
    assertThat(count).isEqualTo(cantidad);
  }

  @Cuando("creo una reserva para el estudiante {string} con legajo {string} en la sala {string} el día {string} de {string} a {string}")
  public void crearReservaFlujo(
      String nombre, String legajo, String sala, String fecha, String horaInicio, String horaFin) {
    String body =
        String.format(
            "{\"nombreEstudiante\":\"%s\",\"legajo\":\"%s\"," +
            "\"salaNombre\":\"%s\",\"fecha\":\"%s\"," +
            "\"horaInicio\":\"%s\",\"horaFin\":\"%s\"}",
            nombre, legajo, sala, fecha, horaInicio, horaFin);
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    respuesta = restTemplate.postForEntity("/reservas", new HttpEntity<>(body, headers), String.class);
  }

  @Entonces("la reserva se crea con código {string} y estado {string}")
  public void reservaCreadaConCodigoYEstado(String codigo, String estado) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(201);
    assertThat(respuesta.getBody()).contains(codigo);
    assertThat(respuesta.getBody()).containsIgnoringCase(estado);
  }

  @Cuando("cancelo la reserva {string}")
  public void cancelarReservaFlujo(String codigoReserva) {
    respuesta =
        restTemplate.exchange("/reservas/" + codigoReserva, HttpMethod.DELETE, null, String.class);
  }

  @Entonces("la reserva queda en estado {string}")
  public void reservaQuedaEnEstadoFlujo(String estadoEsperado) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    assertThat(respuesta.getBody()).containsIgnoringCase(estadoEsperado);
  }

  @Entonces("los turnos disponibles incluyen {string} y {string}")
  public void turnosDisponiblesIncluyen(String hora1, String hora2) {
    assertThat(respuesta.getStatusCode().value()).isEqualTo(200);
    assertThat(respuesta.getBody()).contains(hora1);
    assertThat(respuesta.getBody()).contains(hora2);
  }

  @Cuando("creo una reserva manual para el estudiante {string} con legajo {string} en la sala {string} el día {string} de {string} a {string}")
  public void crearReservaManualFlujo(
      String nombre, String legajo, String sala, String fecha, String horaInicio, String horaFin) {
    LocalDate fechaLocal = LocalDate.parse(fecha, FECHA_FMT);
    LocalDateTime inicio = LocalDateTime.of(fechaLocal, LocalTime.parse(horaInicio, HORA_FMT));
    turnoRepository.buscarPorSalaYFecha(sala, fechaLocal).stream()
        .filter(t -> t.getFechaHoraInicio().equals(inicio))
        .findFirst()
        .ifPresent(t -> t.setTipoConfirmacion(TipoConfirmacion.MANUAL));
    String body =
        String.format(
            "{\"nombreEstudiante\":\"%s\",\"legajo\":\"%s\","
                + "\"salaNombre\":\"%s\",\"fecha\":\"%s\","
                + "\"horaInicio\":\"%s\",\"horaFin\":\"%s\"}",
            nombre, legajo, sala, fecha, horaInicio, horaFin);
    HttpHeaders headers = new HttpHeaders();
    headers.setContentType(MediaType.APPLICATION_JSON);
    respuesta = restTemplate.postForEntity("/reservas", new HttpEntity<>(body, headers), String.class);
  }

  @Cuando("confirmo la reserva {string}")
  public void confirmarReservaFlujo(String codigoReserva) {
    respuesta = restTemplate.postForEntity("/reservas/" + codigoReserva + "/confirmar", null, String.class);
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
    if (ultimoTurnoPreparado == null) {
      return;
    }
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