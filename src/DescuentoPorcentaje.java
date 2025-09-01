public class DescuentoPorcentaje extends DescuentoDecorator {
    private final double porcentaje;

    public DescuentoPorcentaje(Descuento componente, double porcentaje) {
        super(componente);
        this.porcentaje = porcentaje;
    }

    public double aplicar(double precio, String categoriaProducto) {
        double base = super.aplicar(precio, categoriaProducto);
        return base * (1 - porcentaje / 100.0);
    }
}
