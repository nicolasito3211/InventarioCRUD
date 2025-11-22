package com.nicolas.inventariocrud;

public class InventarioCRUD {

    public static void main(String[] args) {

        System.out.println("Probando conexión a MySQL...");
        ConexionBD.conectar();

        ProductoDAO dao = new ProductoDAO();

        // Crear un producto
        Producto p = new Producto(0, "Arroz", 10, 2500.0);
        dao.insertarProducto(p);

        // Listar productos
        for (Producto prod : dao.listarProductos()) {
            System.out.println(
                prod.getId() + " - " + prod.getNombre() + " - " + prod.getCantidad() + " - " + prod.getPrecio()
            );
        }
    }
}
