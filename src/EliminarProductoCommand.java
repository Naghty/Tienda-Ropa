public class EliminarProductoCommand implements Command {
    private Pedido pedido;
    private Producto producto;

    public EliminarProductoCommand(Pedido pedido, Producto producto) {
        this.pedido = pedido;
        this.producto = producto;
    }

    public void ejecutar() {
        pedido.eliminarProducto(producto);
    }
}
