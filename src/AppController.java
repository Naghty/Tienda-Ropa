import java.util.ArrayList;
import java.util.List;

public class AppController {
    private Usuario usuario;
    private Pedido pedido;
    private ConsolaView vista;
    private List<Producto> catalogo;

    public AppController(Usuario usuario, Pedido pedido, ConsolaView vista) {
        this.usuario = usuario;
        this.pedido = pedido;
        this.vista = vista;
        this.catalogo = new ArrayList<>();
        catalogo.add(new Producto(1, "Polera Basica", "ropa", 9990));
        catalogo.add(new Producto(2, "Pantalon Skinny", "ropa", 19990));
        catalogo.add(new Producto(3, "Zapatillas Urban", "calzado", 34990));
    }

    public void mostrarUsuario() {
        vista.mostrarUsuario(usuario.getNombre());
    }

    public void mostrarCatalogo() {
        vista.mostrarCatalogo(catalogo);
    }

    public void agregarProducto(int id) {
        Producto p = buscarPorId(id);
        if (p != null) {
            Producto copia = new Producto(p.getId(), p.getNombre(), p.getCategoria(), p.getPrecio());
            new AgregarProductoCommand(pedido, copia).ejecutar();
            System.out.println(">> Agregado: " + copia.getNombre());
        }
    }

    public void eliminarPorPosicion(int index) {
        if (index >= 0 && index < pedido.getCarrito().size()) {
            Producto p = pedido.getCarrito().get(index);
            new EliminarProductoCommand(pedido, p).ejecutar();
            System.out.println(">> Eliminado: " + p.getNombre());
        } else {
            System.out.println("Posicion invalida");
        }
    }

    public void mostrarCarrito() {
        vista.mostrarCarrito(pedido);
    }

    public void aplicarDescuento(double porcentaje) {
        Descuento base = new ProductoBase();
        Descuento descuento = new DescuentoPorcentaje(base, porcentaje);
        DiscountManager.getInstance().setDescuento(descuento);
        System.out.println(">> Descuento aplicado: " + porcentaje + "%");
    }

    private Producto buscarPorId(int id) {
        return catalogo.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}
