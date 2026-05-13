package com.techlab.productos;

import java.util.ArrayList;
import java.util.List;

public class GestionDeInventario {

    private List<Producto> productos;

    public GestionDeInventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public void eliminarProductPorID(int id) {
        for (Producto producto : productos) // por cada producto en productos si comparte ID lo remuevo
        {
            if (producto.getId() == id) {
                productos.remove(producto);
                return; // para que no siga iterando después de eliminar el producto
            }
        }
    }

    public void actualizarStock(int id, int nuevoStock) {
        for (Producto producto : productos) // por cada producto en productos si comparte ID seteo el nuevo stock
        {
            if (producto.getId() == id) {
                producto.setStock(nuevoStock);
                return; // para que no siga iterando después de actualizar el stock
            } else {
                System.out.println("No se encontró el producto con ID: " + id);
            }
        }
    }

    public void listarProductos() {
        if (productos.isEmpty())
            System.out.println("No hay productos registrados.");
        else {
            for (Producto producto : productos) {
                System.out.println("ID: " + producto.getId());
                System.out.println("Nombre: " + producto.getNombre());
                System.out.println("Precio: " + producto.getPrecio());
                System.out.println("Stock: " + producto.getStock());
                System.out.println("-----------------------------");
            }
        }
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public Producto buscarProductoPorID(int id) {
        for (Producto producto : productos) // por cada producto en productos si comparte ID devuelvo
        {
            if (producto.getId() == id) {
                return producto;
            }
        }
        return null; // Si no se encuentra el producto, se devuelve null
    }
}
