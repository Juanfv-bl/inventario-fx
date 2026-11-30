package inventario.model;

public abstract class Producto implements Identificable {

    public static final String TIPO_FISICO = "FISICO";
    public static final String TIPO_DIGITAL = "DIGITAL";

    private int idProducto;
    private String nombre;
    private double precio;
    private int stock;
    private Categoria categoria;

    public Producto(int idProducto, String nombre, double precio, int stock, Categoria categoria) {
        this.idProducto = idProducto;
        setNombre(nombre);
        setPrecio(precio);
        setStock(stock);
        setCategoria(categoria);
    }

    public abstract String obtenerTipo();

    public abstract double calcularValorInventario();

    @Override
    public int obtenerId() {
        return idProducto;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio.");
        }
        if (nombre.trim().length() > 100) {
            throw new IllegalArgumentException("El nombre del producto no puede superar los 100 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        if (precio <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero.");
        }
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Debe seleccionar una categoría para el producto.");
        }
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return nombre + " (" + obtenerTipo() + ")";
    }
}
