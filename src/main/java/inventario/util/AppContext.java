package inventario.util;

import inventario.dao.CategoriaDAOImpl;
import inventario.dao.ProductoDAOImpl;
import inventario.repository.CategoriaRepository;
import inventario.repository.ProductoRepository;

public final class AppContext {

    private static final AppContext INSTANCIA = new AppContext();

    private final CategoriaRepository categoriaRepository = new CategoriaRepository(new CategoriaDAOImpl());
    private final ProductoRepository productoRepository = new ProductoRepository(new ProductoDAOImpl());

    private AppContext() {
    }

    public static AppContext getInstancia() {
        return INSTANCIA;
    }

    public CategoriaRepository categorias() {
        return categoriaRepository;
    }

    public ProductoRepository productos() {
        return productoRepository;
    }
}
