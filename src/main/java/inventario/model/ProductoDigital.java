package inventario.model;

public class ProductoDigital extends Producto {

    public ProductoDigital(int idProducto, String nombre, double precio, int stock, Categoria categoria) {
        super(idProducto, nombre, precio, stock, categoria);
    }

    @Override
    public String obtenerTipo() {
        return TIPO_DIGITAL;
    }

    @Override
    public double calcularValorInventario() {
        return 0;
    }
}
