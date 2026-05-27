package controller;

import model.GrafoPonderado;
import model.EstacionAgua;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Lógica para leer el grafo desde un archivo CSV.
 */
public class GestorArchivos {

    /**
     * Carga las aristas desde un archivo CSV al grafo.
     */
    public static boolean cargarDesdeCSV(String ruta, GrafoPonderado grafo) {
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                linea = linea.trim();
                if (linea.isEmpty())
                    continue;

                // Formato esperado: origen,destino,peso
                String[] partes = linea.split(",");
                if (partes.length >= 3) {
                    EstacionAgua origen = obtenerOCrearEstacion(grafo, partes[0].trim(), partes[0].trim());
                    EstacionAgua destino = obtenerOCrearEstacion(grafo, partes[1].trim(), partes[1].trim());
                    double peso = Double.parseDouble(partes[2].trim());
                    grafo.agregarTuberia(origen, destino, peso);
                }
            }
            return true;
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
            return false;
        }
    }

    private static EstacionAgua obtenerOCrearEstacion(GrafoPonderado grafo, String id, String nombre) {
        EstacionAgua e = grafo.getEstacionPorId(id);
        if (e == null) {
            e = new EstacionAgua(id, nombre);
            grafo.agregarEstacion(e);
        }
        return e;
    }
}
