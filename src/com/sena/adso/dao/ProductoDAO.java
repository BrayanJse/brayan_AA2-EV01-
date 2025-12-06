package com.sena.adso.dao;

import com.sena.adso.model.Producto;
import com.sena.adso.util.ConexionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Data Access Object (DAO) para la entidad Producto.
 * Implementa las operaciones CRUD (Create, Read, Update, Delete)
 * separando la lógica de persistencia de la lógica de negocio.
 * Cumple con el estándar de nombramiento de clases (PascalCase).
 */
public class ProductoDAO {

  // Nombramiento de variable (camelCase)
  private Connection conexion;

  public ProductoDAO() {
    // Inicializa la conexión al construir el DAO
    this.conexion = ConexionDB.obtenerConexion();
  }

  /**
   * Funcionalidad de INSERCIÓN (CREATE).
   * 
   * @param producto Objeto Producto a insertar.
   * @return El ID generado por la base de datos, o -1 si falla.
   */
  // Nombramiento de método (camelCase)
  public int insertarProducto(Producto producto) {
    // Nombramiento de variables (camelCase)
    String sql = "INSERT INTO productos (nombre, precio) VALUES (?, ?)";
    int idGenerado = -1;

    // Uso de try-with-resources para asegurar el cierre de PreparedStatement
    try (PreparedStatement statement = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
      statement.setString(1, producto.getNombre());
      statement.setDouble(2, producto.getPrecio());

      int filasAfectadas = statement.executeUpdate();

      if (filasAfectadas > 0) {
        // Obtener el ID autoincremental generado
        try (ResultSet rs = statement.getGeneratedKeys()) {
          if (rs.next()) {
            idGenerado = rs.getInt(1);
            producto.setId(idGenerado); // Opcional: actualizar el ID en el objeto
          }
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al insertar producto: " + e.getMessage());
    }
    return idGenerado;
  }

  /**
   * Funcionalidad de CONSULTA (READ - por ID).
   * 
   * @param id ID del producto a buscar.
   * @return Objeto Producto encontrado o null si no existe.
   */
  public Producto obtenerProductoPorId(int id) {
    String sql = "SELECT id_producto, nombre, precio FROM productos WHERE id_producto = ?";
    Producto producto = null;

    try (PreparedStatement statement = conexion.prepareStatement(sql)) {
      statement.setInt(1, id);
      // Uso de try-with-resources para asegurar el cierre de ResultSet
      try (ResultSet resultSet = statement.executeQuery()) {
        if (resultSet.next()) {
          // Mapeo del resultado a objeto (Model)
          String nombre = resultSet.getString("nombre");
          double precio = resultSet.getDouble("precio");
          producto = new Producto(id, nombre, precio);
        }
      }
    } catch (SQLException e) {
      System.err.println("Error al consultar producto por ID: " + e.getMessage());
    }
    return producto;
  }

  /**
   * Funcionalidad de CONSULTA (READ - Listar Todos).
   * 
   * @return Lista de todos los productos.
   */
  public List<Producto> listarProductos() {
    String sql = "SELECT id_producto, nombre, precio FROM productos ORDER BY id_producto ASC";
    // Nombramiento de variables (camelCase)
    List<Producto> listaProductos = new ArrayList<>();

    try (PreparedStatement statement = conexion.prepareStatement(sql);
        ResultSet resultSet = statement.executeQuery()) {

      while (resultSet.next()) {
        int id = resultSet.getInt("id_producto");
        String nombre = resultSet.getString("nombre");
        double precio = resultSet.getDouble("precio");
        listaProductos.add(new Producto(id, nombre, precio));
      }
    } catch (SQLException e) {
      System.err.println("Error al listar productos: " + e.getMessage());
    }
    return listaProductos;
  }

  /**
   * Funcionalidad de ACTUALIZACIÓN (UPDATE).
   * 
   * @param producto Objeto Producto con los datos actualizados, incluyendo el ID.
   * @return true si la actualización fue exitosa, false en caso contrario.
   */
  public boolean actualizarProducto(Producto producto) {
    String sql = "UPDATE productos SET nombre = ?, precio = ? WHERE id_producto = ?";
    try (PreparedStatement statement = conexion.prepareStatement(sql)) {
      statement.setString(1, producto.getNombre());
      statement.setDouble(2, producto.getPrecio());
      statement.setInt(3, producto.getId());

      int filasAfectadas = statement.executeUpdate();
      return filasAfectadas > 0;
    } catch (SQLException e) {
      System.err.println("Error al actualizar producto: " + e.getMessage());
      return false;
    }
  }

  /**
   * Funcionalidad de ELIMINACIÓN (DELETE).
   * 
   * @param id ID del producto a eliminar.
   * @return true si la eliminación fue exitosa, false en caso contrario.
   */
  public boolean eliminarProducto(int id) {
    String sql = "DELETE FROM productos WHERE id_producto = ?";
    try (PreparedStatement statement = conexion.prepareStatement(sql)) {
      statement.setInt(1, id);

      int filasAfectadas = statement.executeUpdate();
      return filasAfectadas > 0;
    } catch (SQLException e) {
      System.err.println("Error al eliminar producto: " + e.getMessage());
      return false;
    }
  }
}