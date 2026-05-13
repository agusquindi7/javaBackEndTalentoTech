package com.techlab.pedidos;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    public static int contadorId = 1; // Contador para generar IDs únicos
    private int id;
    public List<LineaPedido> lineasPedido;

    // CONSTRUCTOR
    public Pedido() {
        this.id = contadorId++;
        this.lineasPedido = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void agregarLineaPedido(LineaPedido linea) {
        lineasPedido.add(linea);
    }

    public double calcularTotal() {
        double total = 0.0;
        for (LineaPedido linea : lineasPedido) {
            total += linea.calcularSubtotal();
        }
        return total;
    }

    public void mostrarTicket() {
        System.out.println("Pedido ID: " + id);
        System.out.println("Detalles del Pedido:");
        for (LineaPedido linea : lineasPedido) {
            System.out.println("- " + linea.getProducto().getNombre() + " x " + linea.getCantidad() + " = $"
                    + linea.calcularSubtotal());
        }
        System.out.println("Total: $" + calcularTotal());
    }
}
