package com.techlab.pedidos;

import com.techlab.productos.Producto;

public class LineaPedido {
    public Producto producto;
    public int cantidad;

    // CONSTRUCTOR
    public LineaPedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    // SUBTOTAL
    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    // GETTERS
    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}
