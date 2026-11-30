package inventario.model;

public class ProductoFisico extends Producto {

    public ProductoFisico(int idProducto, String nombre, double precio, int stock, Categoria categoria) {
        super(idProducto, nombre, precio, stock, categoria);
    }

    @Override
    public String obtenerTipo() {
        return TIPO_FISICO;
    }

    @Override
    public double calcularValorInventario() {
        return getPrecio() * getStock();
    }
}
