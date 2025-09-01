public abstract class DescuentoDecorator implements Descuento {
    protected Descuento componente;

    public DescuentoDecorator(Descuento componente) {
        this.componente = componente;
    }

    public double aplicar(double precio, String categoriaProducto) {
        return componente.aplicar(precio, categoriaProducto);
    }
}
