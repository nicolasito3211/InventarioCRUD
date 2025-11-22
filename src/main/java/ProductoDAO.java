package com.nicolas.inventariocrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    // INSERTAR --------------------------------------------------------------
    public void insertarProducto(Producto p) {
        String sql = "INSERT INTO productos(nombre, cantidad, precio) VALUES (?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
            stmt.setInt(2, p.getCantidad());
            stmt.setDouble(3, p.getPrecio());

            stmt.executeUpdate();
            System.out.println("✔ Producto insertado correctamente");

        } catch (SQLException e) {
            System.out.println("❌ Error al insertar: " + e.getMessage());
        }
    }

    // LISTAR --------------------------------------------------------------
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";

        try (Connection conn = ConexionBD.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getInt("cantidad"),
                    rs.getDouble("precio")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            System.out.println("❌ Error al listar productos: " + e.getMessage());
        }
        return lista;
    }

    // ACTUALIZAR --------------------------------------------------------------
    public void actualizarProducto(Producto p) {
        String sql = "UPDATE productos SET nombre=?, cantidad=?, precio=? WHERE id=?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, p.getNombre());
            stmt.setInt(2, p.getCantidad());
            stmt.setDouble(3, p.getPrecio());
            stmt.setInt(4, p.getId());

            stmt.executeUpdate();
            System.out.println("✔ Producto actualizado correctamente");

        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        }
    }

    // ELIMINAR --------------------------------------------------------------
    public void eliminarProducto(int id) {
        String sql = "DELETE FROM productos WHERE id=?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

            System.out.println("✔ Producto eliminado correctamente");

        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        }
    }
}
