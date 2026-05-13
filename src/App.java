import com.techlab.productos.Producto;
import com.techlab.productos.GestionDeInventario;
import com.techlab.pedidos.Pedido;
import com.techlab.excepciones.StockInsuficienteException;
import com.techlab.pedidos.LineaPedido;

public class App {
    public static void main(String[] args) throws Exception {
        // Instanciamos el scanner para leer teclado
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        // Instanciamos nuestra lógica de inventario
        GestionDeInventario gestion = new GestionDeInventario();
        // Lista global para guardar los pedidos realizados
        java.util.List<Pedido> historialPedidos = new java.util.ArrayList<>();
        // Variable para la opción del menú
        int opcion = 0;

        do {
            System.out.println("=== Menú Principal ===");
            System.out.println("1. Agregar producto al inventario");
            System.out.println("2. Actualizar stock de un producto");
            System.out.println("3. Crear pedido");
            System.out.println("4. Mostrar ticket de un pedido");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            if (opcion > 4) {
                System.out.println("Opción inválida. Por favor, seleccione una opción válida.");
                continue; // Volver al inicio del bucle para mostrar el menú nuevamente
            } else {
                switch (opcion) {
                    case 1:
                        try {
                            System.out.print("Ingrese el nombre del producto: ");
                            String nombre = scanner.next();
                            scanner.nextLine();
                            System.out.print("Ingrese el precio del producto: ");
                            double precio = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Ingrese el stock del producto: ");
                            int stock = scanner.nextInt();
                            scanner.nextLine();
                            Producto nuevoProducto = new Producto(nombre, precio, stock);
                            gestion.agregarProducto(nuevoProducto);
                            System.out.println("Producto agregado exitosamente.");
                        } catch (Exception e) {
                            System.out.println("Error al agregar el producto: " + e.getMessage());
                        }
                        break;
                    case 2:
                        try {
                            System.out.print("Ingrese el ID del producto: ");
                            int id = scanner.nextInt();

                            // 1. Buscamos si existe antes de pedir el stock
                            Producto p = gestion.buscarProductoPorID(id);

                            if (p != null) {
                                System.out.print("Ingrese el nuevo stock del producto: ");
                                int nuevoStock = scanner.nextInt();

                                // 2. Si existe, actualizamos
                                gestion.actualizarStock(id, nuevoStock);
                                System.out.println("✅ Stock actualizado exitosamente para: " + p.getNombre());
                            } else {
                                // 3. Si no existe, avisamos al usuario
                                System.out.println("❌ Error: No existe un producto con el ID " + id);
                            }

                        } catch (Exception e) {
                            System.out.println("❌ Error: Ingreso de datos inválido.");
                            scanner.nextLine(); // Limpiamos el buffer por si metieron letras
                        }
                        break;
                    case 3:
                        try {
                            System.out.print("ID Producto: ");
                            int id = scanner.nextInt();
                            System.out.print("Cantidad: ");
                            int cant = scanner.nextInt();

                            Producto p = gestion.buscarProductoPorID(id);

                            if (p == null) {
                                System.out.println("❌ Producto no encontrado.");
                            } else {
                                if (cant > p.getStock()) {
                                    throw new StockInsuficienteException("¡Error! Solo hay " + p.getStock());
                                }

                                // CREAR EL PEDIDO Y GUARDARLO (Esto te faltaba)
                                Pedido nuevoPedido = new Pedido();
                                nuevoPedido.agregarLineaPedido(new LineaPedido(p, cant));
                                p.setStock(p.getStock() - cant);

                                historialPedidos.add(nuevoPedido); // <--- CLAVE PARA EL CASE 4

                                System.out.println("✅ Pedido #" + nuevoPedido.getId() + " creado con éxito.");
                                nuevoPedido.mostrarTicket();
                            }
                        } catch (StockInsuficienteException e) {
                            System.out.println(e.getMessage());
                        } catch (Exception e) {
                            System.out.println("❌ Datos inválidos.");
                            scanner.nextLine();
                        }
                        break;
                    case 4:
                        System.out.print("Ingrese el ID del pedido a buscar: ");
                        int idBusca = scanner.nextInt();
                        boolean encontrado = false;

                        for (Pedido p : historialPedidos) {
                            if (p.getId() == idBusca) { // Necesitás el getter getId() en la clase Pedido
                                p.mostrarTicket();
                                encontrado = true;
                                break;
                            }
                        }
                        if (!encontrado)
                            System.out.println("❌ Pedido no encontrado.");
                        break;
                    default:
                        break;
                }
            }
            scanner.nextLine(); // Limpiar el buffer
        } while (opcion != 0);
        scanner.close();
    }
}
