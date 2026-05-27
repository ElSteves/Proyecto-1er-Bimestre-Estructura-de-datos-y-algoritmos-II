package model;

import java.util.Objects;

/**
 * Representa el vértice/nodo de la red de agua.
 */
public class EstacionAgua {
    private String id;
    private String nombre;

    public EstacionAgua(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EstacionAgua that = (EstacionAgua) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return nombre + " (" + id + ")";
    }
}
