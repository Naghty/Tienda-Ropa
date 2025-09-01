public class DiscountManager {
    private static DiscountManager instancia;
    private Descuento descuentoActual;

    private DiscountManager() { }

    public static DiscountManager getInstance() {
        if (instancia == null) {
            instancia = new DiscountManager();
        }
        return instancia;
    }

    public void setDescuento(Descuento d) { this.descuentoActual = d; }

    public double aplicarDescuento(double precio, String categoria) {
        if (descuentoActual == null) return precio;
        return descuentoActual.aplicar(precio, categoria);
    }
}
