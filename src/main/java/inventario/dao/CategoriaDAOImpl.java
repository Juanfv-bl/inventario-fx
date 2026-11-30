package inventario.dao;

import inventario.model.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class CategoriaDAOImpl implements CategoriaDAO {

    private static final String SQL_LISTAR =
            "SELECT id_categoria, nombre, descripcion FROM categoria ORDER BY nombre";
    private static final String SQL_BUSCAR =
            "SELECT id_categoria, nombre, descripcion FROM categoria WHERE id_categoria = ?";
    private static final String SQL_INSERTAR =
            "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";
    private static final String SQL_ACTUALIZAR =
            "UPDATE categoria SET nombre = ?, descripcion = ? WHERE id_categoria = ?";
    private static final String SQL_ELIMINAR =
            "DELETE FROM categoria WHERE id_categoria = ?";
    private static final String SQL_CONTAR_PRODUCTOS =
            "SELECT COUNT(*) FROM producto WHERE id_categoria = ?";

    @Override
    public ArrayList<Categoria> listar() throws SQLException {
        ArrayList<Categoria> categorias = new ArrayList<>();
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categorias.add(mapear(rs));
            }
        }
        return categorias;
    }

    @Override
    public Categoria buscarPorId(int idCategoria) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR)) {
            ps.setInt(1, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public void insertar(Categoria categoria) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    categoria.setIdCategoria(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Categoria categoria) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, categoria.getNombre());
            ps.setString(2, categoria.getDescripcion());
            ps.setInt(3, categoria.getIdCategoria());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int idCategoria) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean tieneProductos(int idCategoria) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_CONTAR_PRODUCTOS)) {
            ps.setInt(1, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        }
    }

    private Categoria mapear(ResultSet rs) throws SQLException {
        return new Categoria(rs.getInt("id_categoria"), rs.getString("nombre"), rs.getString("descripcion"));
    }
}
