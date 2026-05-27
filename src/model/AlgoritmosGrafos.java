package model;

import java.util.*;

/**
 * Contiene los algoritmos sobre el grafo (BFS, Prim).
 */
public class AlgoritmosGrafos {
    
    public static class ResultadoPrim {
        public GrafoPonderado arbolExpansionMinima;
        public long tiempoEjecucionMs;
        public int iteraciones;
        public double costoOriginal;
        public double costoOptimizado;
    }

    /**
     * Verifica mediante BFS si el grafo es conexo (todos los nodos accesibles).
     */
    public static boolean ejecutarBFS(GrafoPonderado grafo) {
        List<EstacionAgua> estaciones = grafo.getEstaciones();
        if (estaciones.isEmpty()) return true;

        Set<EstacionAgua> visitados = new HashSet<>();
        Queue<EstacionAgua> cola = new LinkedList<>();

        EstacionAgua inicio = estaciones.get(0);
        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            EstacionAgua actual = cola.poll();
            for (Tuberia t : grafo.getListaAdyacencia().get(actual)) {
                if (!visitados.contains(t.getDestino())) {
                    visitados.add(t.getDestino());
                    cola.add(t.getDestino());
                }
            }
        }

        return visitados.size() == estaciones.size();
    }

    /**
     * Aplica el algoritmo de Prim para encontrar el Árbol de Expansión Mínimo (MST).
     */
    public static ResultadoPrim ejecutarPrim(GrafoPonderado grafo) {
        long inicioTiempo = System.currentTimeMillis();
        int iteraciones = 0;
        
        ResultadoPrim resultado = new ResultadoPrim();
        resultado.arbolExpansionMinima = new GrafoPonderado();
        resultado.costoOriginal = grafo.obtenerCostoTotal();
        
        List<EstacionAgua> estaciones = grafo.getEstaciones();
        if (estaciones.isEmpty()) {
            resultado.tiempoEjecucionMs = 0;
            return resultado;
        }

        Set<EstacionAgua> visitados = new HashSet<>();
        // Cola de prioridad para seleccionar siempre la arista de menor peso (O(log V))
        PriorityQueue<Tuberia> pq = new PriorityQueue<>();

        EstacionAgua inicio = estaciones.get(0);
        visitados.add(inicio);
        resultado.arbolExpansionMinima.agregarEstacion(inicio);
        
        // Agregar todas las aristas adyacentes al nodo inicial
        pq.addAll(grafo.getListaAdyacencia().get(inicio));

        while (!pq.isEmpty() && visitados.size() < estaciones.size()) {
            iteraciones++;
            Tuberia aristaMinima = pq.poll();
            EstacionAgua destino = aristaMinima.getDestino();

            if (!visitados.contains(destino)) {
                visitados.add(destino);
                resultado.arbolExpansionMinima.agregarTuberia(
                    aristaMinima.getOrigen(), destino, aristaMinima.getPeso()
                );
                
                // Añadir nuevas aristas a la PriorityQueue
                for (Tuberia t : grafo.getListaAdyacencia().get(destino)) {
                    if (!visitados.contains(t.getDestino())) {
                        pq.add(t);
                    }
                }
            }
        }

        resultado.costoOptimizado = resultado.arbolExpansionMinima.obtenerCostoTotal();
        resultado.tiempoEjecucionMs = System.currentTimeMillis() - inicioTiempo;
        resultado.iteraciones = iteraciones;

        return resultado;
    }
}
