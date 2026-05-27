package view;

import java.util.Scanner;
import java.util.Map;
import java.util.List;
import model.GrafoPonderado;
import model.EstacionAgua;
import model.Tuberia;
import model.AlgoritmosGrafos.ResultadoPrim;

/**
 * Encargada de imprimir menús y presentar resultados en consola.
 */
public class ConsolaVista {
    private Scanner scanner;

    public ConsolaVista() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMenu() {
        System.out.println("\n=== OPTIMIZACIÓN DE REDES DE AGUA POTABLE ===");
        System.out.println("1. Cargar red desde archivo CSV");
        System.out.println("2. Insertar estación/tubería manualmente");
        System.out.println("3. Generar red aleatoria");
        System.out.println("4. Ver red actual (Grafo)");
        System.out.println("5. Validar conectividad de la red (BFS)");
        System.out.println("6. Optimizar red (Algoritmo de Prim)");
        System.out.println("7. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String pedirRutaArchivo() {
        System.out.print("Ingrese la ruta del archivo CSV: ");
        return scanner.nextLine();
    }
    
    public String pedirDato(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void imprimirGrafoEnConsola(GrafoPonderado grafo) {
        System.out.println("\n--- Lista de Adyacencia de la Red ---");
        Map<EstacionAgua, List<Tuberia>> listaAdy = grafo.getListaAdyacencia();
        if (listaAdy.isEmpty()) {
            System.out.println("El grafo está vacío.");
            return;
        }
        for (Map.Entry<EstacionAgua, List<Tuberia>> entry : listaAdy.entrySet()) {
            System.out.print(entry.getKey().getNombre() + " -> ");
            List<Tuberia> tuberias = entry.getValue();
            for (int i = 0; i < tuberias.size(); i++) {
                System.out.print(tuberias.get(i).getDestino().getNombre() + " (Costo:" + tuberias.get(i).getPeso() + ")");
                if (i < tuberias.size() - 1) System.out.print(", ");
            }
            System.out.println();
        }
    }

    public void mostrarGrafoOriginal(GrafoPonderado grafo) {
        imprimirGrafoEnConsola(grafo);
        System.out.println("\n[!] Abriendo visualización gráfica de la red original...");
        GrafoVisualizadorFX.mostrarGrafo(grafo, "Red Original de Agua Potable");
    }

    public void mostrarResultadosPrim(ResultadoPrim resultado, GrafoPonderado original) {
        System.out.println("\n=== RESULTADOS DE OPTIMIZACIÓN (PRIM) ===");
        System.out.println("Red Optimizada (Árbol de Expansión Mínimo):");
        imprimirGrafoEnConsola(resultado.arbolExpansionMinima);
        
        System.out.println("\nCosto total red original:   " + String.format("%.2f", resultado.costoOriginal));
        System.out.println("Costo total red optimizada: " + String.format("%.2f", resultado.costoOptimizado));
        System.out.println("Ahorro obtenido:            " + String.format("%.2f", (resultado.costoOriginal - resultado.costoOptimizado)));
        System.out.println("Tiempo de ejecución:        " + resultado.tiempoEjecucionMs + " ms");
        System.out.println("Iteraciones en PriorityQueue: " + resultado.iteraciones);
        System.out.println("=========================================");
        
        System.out.println("\n[!] Abriendo comparativa visual del Árbol de Expansión Mínimo...");
        GrafoVisualizadorFX.mostrarComparativa(original, resultado.arbolExpansionMinima, "Optimización: Algoritmo de Prim (MST)");
    }
}
