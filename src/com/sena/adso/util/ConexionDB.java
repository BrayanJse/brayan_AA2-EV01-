package com.sena.adso.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase de utilidad para gestionar la conexión a la base de datos MySQL (JDBC).
 * Cumple con el estándar de nombramiento de clases (PascalCase).
 */
public class ConexionDB {

  // Configuración de la base de datos (Constantes en UPPER_SNAKE_CASE)
  private static final String URL = "jdbc:mysql://localhost:3306/adso_db";
  private static final String USUARIO = "root";
  private static final String CLAVE = "";

  // Nombramiento de variable estática (camelCase)
  private static Connection conexion = null;

  /**
   * Nombramiento de método (camelCase): Establece y retorna la conexión.
   * 
   * @return Objeto Connection o null si falla.
   */
  public static Connection obtenerConexion() {
    if (conexion == null) {
      try {
        // 1. Cargar el driver JDBC (necesario para Java 8 o anteriores)
        Class.forName("com.mysql.cj.jdbc.Driver");

        // 2. Establecer la conexión
        conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
        System.out.println("Conexión exitosa a la base de datos.");
      } catch (ClassNotFoundException e) {
        System.err.println(
            "Error: No se encontró el driver JDBC. ¿Está el archivo JAR en /lib/ y configurado en .vscode/settings.json?");
        e.printStackTrace();
      } catch (SQLException e) {
        System.err
            .println("Error de conexión a la base de datos. Verifique URL, usuario, clave y que MySQL esté corriendo.");
        e.printStackTrace();
      }
    }
    return conexion;
  }

  /**
   * Cierra la conexión a la base de datos.
   */
  public static void cerrarConexion() {
    if (conexion != null) {
      try {
        conexion.close();
        // Opcional: Reiniciar la conexión a null si se desea volver a abrir
        conexion = null;
        System.out.println("Conexión cerrada.");
      } catch (SQLException e) {
        System.err.println("Error al cerrar la conexión.");
        e.printStackTrace();
      }
    }
  }
}