package inventario.dao;

import inventario.model.Categoria;
import inventario.model.Producto;
import inventario.model.ProductoFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class ProductoDAOImpl implements ProductoDAO {

    private static final String SQL_BASE =
            "SELECT p.id_producto, p.nombre, p.precio, p.stock, p.tipo, "
                    + "c.id_categoria, c.nombre AS nombre_categoria, c.descripcion "
                    + "FROM producto p INNER JOIN categoria c ON p.id_categoria = c.id_categoria ";
    private static final String SQL_LISTAR = SQL_BASE + "ORDER BY p.nombre";
    private static final String SQL_BUSCAR_NOMBRE = SQL_BASE + "WHERE p.nombre LIKE ? ORDER BY p.nombre";
    private static final String SQL_BUSCAR_NOMBRE_CATEGORIA =
            SQL_BASE + "WHERE p.nombre LIKE ? AND p.id_categoria = ? ORDER BY p.nombre";
    private static final String SQL_INSERTAR =
            "INSERT INTO producto (nombre, precio, stock, tipo, id_categoria) VALUES (?, ?, ?, ?, ?)";
    private static final String SQL_ACTUALIZAR =
            "UPDATE producto SET nombre = ?, precio = ?, stock = ?, tipo = ?, id_categoria = ? "
                    + "WHERE id_producto = ?";
    private static final String SQL_ELIMINAR = "DELETE FROM producto WHERE id_producto = ?";

    @Override
    public ArrayList<Producto> listar() throws SQLException {
        ArrayList<Producto> productos = new ArrayList<>();
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_LISTAR);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                productos.add(mapear(rs));
            }
        }
        return productos;
    }

    @Override
    public ArrayList<Producto> buscarProducto(String nombre) throws SQLException {
        ArrayList<Producto> productos = new ArrayList<>();
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_NOMBRE)) {
            ps.setString(1, "%" + nombre + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapear(rs));
                }
            }
        }
        return productos;
    }

    @Override
    public ArrayList<Producto> buscarProducto(String nombre, int idCategoria) throws SQLException {
        ArrayList<Producto> productos = new ArrayList<>();
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_BUSCAR_NOMBRE_CATEGORIA)) {
            ps.setString(1, "%" + nombre + "%");
            ps.setInt(2, idCategoria);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    productos.add(mapear(rs));
                }
            }
        }
        return productos;
    }

    @Override
    public void insertar(Producto producto) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_INSERTAR, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, producto.getNombre());
            ps.setBigDecimal(2, java.math.BigDecimal.valueOf(producto.getPrecio()));
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.obtenerTipo());
            ps.setInt(5, producto.getCategoria().getIdCategoria());
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    producto.setIdProducto(claves.getInt(1));
                }
            }
        }
    }

    @Override
    public void actualizar(Producto producto) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ACTUALIZAR)) {
            ps.setString(1, producto.getNombre());
            ps.setBigDecimal(2, java.math.BigDecimal.valueOf(producto.getPrecio()));
            ps.setInt(3, producto.getStock());
            ps.setString(4, producto.obtenerTipo());
            ps.setInt(5, producto.getCategoria().getIdCategoria());
            ps.setInt(6, producto.getIdProducto());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int idProducto) throws SQLException {
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(SQL_ELIMINAR)) {
            ps.setInt(1, idProducto);
            ps.executeUpdate();
        }
    }

    private Producto mapear(ResultSet rs) throws SQLException {
        Categoria categoria = new Categoria(
                rs.getInt("id_categoria"),
                rs.getString("nombre_categoria"),
                rs.getString("descripcion"));
        return ProductoFactory.crear(
                rs.getString("tipo"),
                rs.getInt("id_producto"),
                rs.getString("nombre"),
                rs.getBigDecimal("precio").doubleValue(),
                rs.getInt("stock"),
                categoria);
    }
}
