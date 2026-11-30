package inventario.model;

import java.util.Objects;

public class Categoria implements Identificable {

    private int idCategoria;
    private String nombre;
    private String descripcion;

    public Categoria(int idCategoria, String nombre, String descripcion) {
        this.idCategoria = idCategoria;
        setNombre(nombre);
        setDescripcion(descripcion);
    }

    public Categoria(String nombre, String descripcion) {
        this(0, nombre, descripcion);
    }

    @Override
    public int obtenerId() {
        return idCategoria;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoría es obligatorio.");
        }
        if (nombre.trim().length() > 80) {
            throw new IllegalArgumentException("El nombre de la categoría no puede superar los 80 caracteres.");
        }
        this.nombre = nombre.trim();
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        String valor = descripcion == null ? "" : descripcion.trim();
        if (valor.length() > 200) {
            throw new IllegalArgumentException("La descripción no puede superar los 200 caracteres.");
        }
        this.descripcion = valor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Categoria otra)) {
            return false;
        }
        return idCategoria == otra.idCategoria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCategoria);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
