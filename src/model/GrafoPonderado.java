package model;

import java.util.*;

/**
 * Implementación de un grafo ponderado no dirigido usando listas de adyacencia.
 */
public class GrafoPonderado {
    private Map<EstacionAgua, List<Tuberia>> listaAdyacencia;

    public GrafoPonderado() {
        this.listaAdyacencia = new HashMap<>();
    }

    /**
     * Añade un nodo al grafo.
     */
    public void agregarEstacion(EstacionAgua estacion) {
        listaAdyacencia.putIfAbsent(estacion, new ArrayList<>());
    }

    /**
     * Añade una arista no dirigida entre dos nodos.
     */
    public void agregarTuberia(EstacionAgua origen, EstacionAgua destino, double peso) {
        agregarEstacion(origen);
        agregarEstacion(destino);
        listaAdyacencia.get(origen).add(new Tuberia(origen, destino, peso));
        listaAdyacencia.get(destino).add(new Tuberia(destino, origen, peso));
    }

    public Map<EstacionAgua, List<Tuberia>> getListaAdyacencia() {
        return listaAdyacencia;
    }

    public List<EstacionAgua> getEstaciones() {
        return new ArrayList<>(listaAdyacencia.keySet());
    }

    public EstacionAgua getEstacionPorId(String id) {
        for (EstacionAgua e : listaAdyacencia.keySet()) {
            if (e.getId().equals(id)) {
                return e;
            }
        }
        return null;
    }

    /**
     * Obtiene el costo total sumando todas las aristas (se divide entre 2 al ser no
     * dirigido).
     */
    public double obtenerCostoTotal() {
        double costo = 0;
        for (List<Tuberia> tuberias : listaAdyacencia.values()) {
            for (Tuberia t : tuberias) {
                costo += t.getPeso();
            }
        }
        return costo / 2;
    }

    public void limpiar() {
        listaAdyacencia.clear();
    }
}
