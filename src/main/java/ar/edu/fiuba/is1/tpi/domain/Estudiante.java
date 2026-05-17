package ar.edu.fiuba.is1.tpi.domain;

public class Estudiante {

  private final String legajo;
  private final String nombre;

  public Estudiante(String legajo, String nombre) {
    this.legajo = legajo;
    this.nombre = nombre;
  }

  public String getLegajo() {
    return legajo;
  }

  public String getNombre() {
    return nombre;
  }
}
