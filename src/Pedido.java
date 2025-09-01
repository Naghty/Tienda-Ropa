import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final List<Producto> carrito = new ArrayList<>();

    public void agregarProducto(Producto p) { carrito.add(p); }
    public void eliminarProducto(Producto p) { carrito.remove(p); }
    public List<Producto> getCarrito() { return carrito; }
    public boolean estaVacio() { return carrito.isEmpty(); }

    public double calcularTotal() {
        double suma = 0.0;
        for (Producto p : carrito) {
            suma += DiscountManager.getInstance().aplicarDescuento(p.getPrecio(), p.getCategoria());
        }
        return suma;
    }
}
