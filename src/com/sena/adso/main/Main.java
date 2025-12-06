package com.sena.adso.main;

import com.sena.adso.dao.ProductoDAO;
import com.sena.adso.model.Producto;
import com.sena.adso.util.ConexionDB;
import java.util.List;

/**
 * Clase principal para demostrar las funcionalidades CRUD del módulo de
 * productos.
 * Módulo de software según requerimientos del proyecto GA7-220501096-AA2-EV01.
 */
public class Main {

  // Método main
  public static void main(String[] args) {

    // Nombramiento de variables (camelCase)
    ProductoDAO productoDAO = new ProductoDAO();
    int idProductoCreado;

    System.out.println("--- PRUEBA DE FUNCIONALIDADES CRUD DEL MÓDULO PRODUCTOS ---");

    // 1. CREATE: Insertar un nuevo producto
    System.out.println("\n1. INSERCIÓN (CREATE)");
    Producto nuevoProducto = new Producto("Silla Ergonómica Pro", 850000.00);
    idProductoCreado = productoDAO.insertarProducto(nuevoProducto);

    if (idProductoCreado != -1) {
      System.out.println("ÉXITO: Producto insertado con ID: " + idProductoCreado);
    } else {
      System.out.println("FALLO: No se pudo insertar el producto.");
    }

    // 2. READ: Listar todos los productos
    System.out.println("\n2. CONSULTA (READ - Listar Todos)");
    List<Producto> lista = productoDAO.listarProductos();
    lista.forEach(p -> System.out.println(p)); // Se utiliza el método toString() del modelo

    // Si hay un producto creado, se usa para las siguientes pruebas
    if (idProductoCreado != -1) {

      // 3. READ: Consultar un producto específico por ID
      System.out.println("\n3. CONSULTA (READ - por ID)");
      Producto productoEncontrado = productoDAO.obtenerProductoPorId(idProductoCreado);
      if (productoEncontrado != null) {
        System.out.println("Producto encontrado: " + productoEncontrado);
      }

      // 4. UPDATE: Actualizar el producto
      System.out.println("\n4. ACTUALIZACIÓN (UPDATE)");
      Producto productoAActualizar = new Producto(idProductoCreado, "Silla Ergonómica XL", 950000.00);
      if (productoDAO.actualizarProducto(productoAActualizar)) {
        System.out.println("ÉXITO: Producto ID " + idProductoCreado + " actualizado.");
        System.out.println("Verificación (READ): " + productoDAO.obtenerProductoPorId(idProductoCreado));
      } else {
        System.out.println("FALLO: No se pudo actualizar el producto ID " + idProductoCreado);
      }

      // 5. DELETE: Eliminar el producto
      System.out.println("\n5. ELIMINACIÓN (DELETE)");
      if (productoDAO.eliminarProducto(idProductoCreado)) {
        System.out.println("ÉXITO: Producto ID " + idProductoCreado + " eliminado.");
      } else {
        System.out.println("FALLO: No se pudo eliminar el producto ID " + idProductoCreado);
      }
    } else {
      System.out.println("No se pudo realizar la prueba de UPDATE/DELETE porque falló la inserción inicial.");
    }

    // Cierra la conexión al finalizar la aplicación
    ConexionDB.cerrarConexion();
  }
}