package inventario.repository;

import inventario.dao.ProductoDAO;
import inventario.model.Producto;

import java.sql.SQLException;
import java.util.ArrayList;

public class ProductoRepository {

    private final ProductoDAO dao;

    public ProductoRepository(ProductoDAO dao) {
        this.dao = dao;
    }

    public ArrayList<Producto> listar() throws SQLException {
        return dao.listar();
    }

    public ArrayList<Producto> buscarProducto(String nombre) throws SQLException {
        return dao.buscarProducto(nombre == null ? "" : nombre.trim());
    }

    public ArrayList<Producto> buscarProducto(String nombre, int idCategoria) throws SQLException {
        return dao.buscarProducto(nombre == null ? "" : nombre.trim(), idCategoria);
    }

    public void registrar(Producto producto) throws SQLException {
        dao.insertar(producto);
    }

    public void modificar(Producto producto) throws SQLException {
        if (producto.getIdProducto() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un producto de la tabla para modificarlo.");
        }
        dao.actualizar(producto);
    }

    public void eliminar(Producto producto) throws SQLException {
        if (producto == null || producto.getIdProducto() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un producto de la tabla para eliminarlo.");
        }
        dao.eliminar(producto.getIdProducto());
    }

    public double calcularValorTotalInventario() throws SQLException {
        double total = 0;
        for (Producto producto : dao.listar()) {
            total += producto.calcularValorInventario();
        }
        return total;
    }
}
