package inventario.dao;

import inventario.model.Categoria;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CategoriaDAO {

    ArrayList<Categoria> listar() throws SQLException;

    Categoria buscarPorId(int idCategoria) throws SQLException;

    void insertar(Categoria categoria) throws SQLException;

    void actualizar(Categoria categoria) throws SQLException;

    void eliminar(int idCategoria) throws SQLException;

    boolean tieneProductos(int idCategoria) throws SQLException;
}
