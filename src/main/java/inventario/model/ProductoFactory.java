package inventario.model;

public final class ProductoFactory {

    private ProductoFactory() {
    }

    public static Producto crear(String tipo, int id, String nombre, double precio, int stock, Categoria categoria) {
        if (tipo == null) {
            throw new IllegalArgumentException("Debe seleccionar el tipo de producto.");
        }
        return switch (tipo.trim().toUpperCase()) {
            case Producto.TIPO_FISICO -> new ProductoFisico(id, nombre, precio, stock, categoria);
            case Producto.TIPO_DIGITAL -> new ProductoDigital(id, nombre, precio, stock, categoria);
            default -> throw new IllegalArgumentException("Tipo de producto no válido: " + tipo);
        };
    }

    public static Producto desdeFormulario(String tipo, int id, String nombre, String precioTexto,
                                           String stockTexto, Categoria categoria) {
        double precio = Double.parseDouble(precioTexto.trim().replace(',', '.'));
        int stock = Integer.parseInt(stockTexto.trim());
        return crear(tipo, id, nombre, precio, stock, categoria);
    }
}
