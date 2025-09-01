import java.util.List;

public class ConsolaView {
    public void mostrarUsuario(String nombre) {
        System.out.println("Bienvenido, " + nombre + "\n");
    }

    public void mostrarCatalogo(List<Producto> productos) {
        System.out.println("=== CATALOGO ===");
        for (Producto p : productos) {
            System.out.println(p.toString());
        }
        System.out.println("================\n");
    }

    public void mostrarCarrito(Pedido pedido) {
        System.out.println("=== CARRITO ===");
        if (pedido.estaVacio()) {
            System.out.println("(vacio)");
        } else {
            int i = 1;
            for (Producto p : pedido.getCarrito()) {
                System.out.println(i + ". " + p.toString());
                i++;
            }
        }
        System.out.println("Total: $" + String.format("%.0f", pedido.calcularTotal()));
        System.out.println("================\n");
    }
}
