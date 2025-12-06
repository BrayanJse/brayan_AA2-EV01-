package com.sena.adso.model;

/**
 * Clase de modelo (Entity) que representa un Producto en la base de datos.
 * Cumple con el estándar de nombramiento de clases (PascalCase).
 */
public class Producto {

  // Nombramiento de variables de instancia (camelCase)
  private int id;
  private String nombre;
  private double precio;

  // Constructor vacío (necesario en muchos frameworks y buena práctica)
  public Producto() {
  }

  // Constructor para inserción (sin ID)
  public Producto(String nombre, double precio) {
    this.nombre = nombre;
    this.precio = precio;
  }

  // Constructor completo
  public Producto(int id, String nombre, double precio) {
    this.id = id;
    this.nombre = nombre;
    this.precio = precio;
  }

  // Métodos Getters y Setters (Nombramiento de métodos: camelCase)

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public double getPrecio() {
    return precio;
  }

  public void setPrecio(double precio) {
    this.precio = precio;
  }

  // Sobrescritura de toString para fácil impresión
  @Override
  public String toString() {
    return "ID: " + id + ", Nombre: " + nombre + ", Precio: " + precio;
  }
}