package inventario.dao;

import inventario.model.Producto;

import java.sql.SQLException;
import java.util.ArrayList;

public interface ProductoDAO {

    ArrayList<Producto> listar() throws SQLException;

    ArrayList<Producto> buscarProducto(String nombre) throws SQLException;

    ArrayList<Producto> buscarProducto(String nombre, int idCategoria) throws SQLException;

    void insertar(Producto producto) throws SQLException;

    void actualizar(Producto producto) throws SQLException;

    void eliminar(int idProducto) throws SQLException;
}
