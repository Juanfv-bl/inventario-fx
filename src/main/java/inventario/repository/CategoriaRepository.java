package inventario.repository;

import inventario.dao.CategoriaDAO;
import inventario.model.Categoria;

import java.sql.SQLException;
import java.util.ArrayList;

public class CategoriaRepository {

    private final CategoriaDAO dao;

    public CategoriaRepository(CategoriaDAO dao) {
        this.dao = dao;
    }

    public ArrayList<Categoria> listar() throws SQLException {
        return dao.listar();
    }

    public void registrar(Categoria categoria) throws SQLException {
        dao.insertar(categoria);
    }

    public void modificar(Categoria categoria) throws SQLException {
        if (categoria.getIdCategoria() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar una categoría de la tabla para modificarla.");
        }
        dao.actualizar(categoria);
    }

    public void eliminar(Categoria categoria) throws SQLException {
        if (categoria == null || categoria.getIdCategoria() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar una categoría de la tabla para eliminarla.");
        }
        if (dao.tieneProductos(categoria.getIdCategoria())) {
            throw new IllegalArgumentException("No se puede eliminar la categoría \"" + categoria.getNombre()
                    + "\" porque tiene productos asociados.");
        }
        dao.eliminar(categoria.getIdCategoria());
    }
}
