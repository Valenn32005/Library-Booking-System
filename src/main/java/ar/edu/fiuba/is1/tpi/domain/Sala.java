package ar.edu.fiuba.is1.tpi.domain;

public class Sala {

  private final String nombre;
  private final int capacidad;

  public Sala(String nombre, int capacidad) {
    this.nombre = nombre;
    this.capacidad = capacidad;
  }

  public String getNombre() {
    return nombre;
  }

  public int getCapacidad() {
    return capacidad;
  }
}
