package controller;

import model.GrafoPonderado;
import model.EstacionAgua;
import model.AlgoritmosGrafos;
import model.AlgoritmosGrafos.ResultadoPrim;
import view.ConsolaVista;
import java.util.Random;

/**
 * Conecta la vista con el modelo. Maneja la lógica y el flujo de la aplicación.
 */
public class GestorRedAgua {
    private GrafoPonderado grafo;
    private ConsolaVista vista;

    public GestorRedAgua(ConsolaVista vista) {
        this.grafo = new GrafoPonderado();
        this.vista = vista;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            vista.mostrarMenu();
            int opcion = vista.leerOpcion();

            switch (opcion) {
                case 1:
                    cargarCSV();
                    break;
                case 2:
                    insertarManual();
                    break;
                case 3:
                    generarAleatoria();
                    break;
                case 4:
                    vista.mostrarGrafoOriginal(grafo);
                    break;
                case 5:
                    validarConexion();
                    break;
                case 6:
                    optimizarRed();
                    break;
                case 7:
                    salir = true;
                    vista.mostrarMensaje("Saliendo del sistema...");
                    break;
                default:
                    vista.mostrarMensaje("Opción no válida. Intente nuevamente.");
            }
        }
    }

    private void cargarCSV() {
        String ruta = vista.pedirRutaArchivo();
        if (GestorArchivos.cargarDesdeCSV(ruta, grafo)) {
            vista.mostrarMensaje("Red cargada exitosamente desde CSV.");
        }
    }

    private void insertarManual() {
        try {
            String nombreOrigen = vista.pedirDato("Nombre/ID de estación origen: ");
            String nombreDestino = vista.pedirDato("Nombre/ID de estación destino: ");
            double peso = Double.parseDouble(vista.pedirDato("Costo/Peso de la tubería: "));

            EstacionAgua origen = obtenerOCrearEstacion(nombreOrigen);
            EstacionAgua destino = obtenerOCrearEstacion(nombreDestino);

            grafo.agregarTuberia(origen, destino, peso);
            vista.mostrarMensaje("Tubería agregada exitosamente.");
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("Error: El peso debe ser un número válido.");
        }
    }

    private EstacionAgua obtenerOCrearEstacion(String idYNombre) {
        EstacionAgua e = grafo.getEstacionPorId(idYNombre);
        if (e == null) {
            e = new EstacionAgua(idYNombre, idYNombre);
        }
        return e;
    }

    private void generarAleatoria() {
        try {
            int numNodos = Integer.parseInt(vista.pedirDato("Ingrese cantidad de estaciones (nodos): "));
            int numAristas = Integer.parseInt(vista.pedirDato("Ingrese cantidad de tuberías (aristas): "));

            if (numAristas < numNodos - 1) {
                vista.mostrarMensaje(
                        "Advertencia: Con " + numAristas + " aristas, la red generada no será conexa en su totalidad.");
            }

            grafo.limpiar();
            Random rand = new Random();
            EstacionAgua[] estaciones = new EstacionAgua[numNodos];
            for (int i = 0; i < numNodos; i++) {
                estaciones[i] = new EstacionAgua("E" + i, "Estacion_" + i);
                grafo.agregarEstacion(estaciones[i]);
            }

            for (int i = 0; i < numAristas; i++) {
                int origenIdx = rand.nextInt(numNodos);
                int destinoIdx = rand.nextInt(numNodos);
                while (origenIdx == destinoIdx) {
                    destinoIdx = rand.nextInt(numNodos);
                }
                double peso = 10 + (90 * rand.nextDouble()); // Peso entre 10 y 100
                peso = Math.round(peso * 100.0) / 100.0;
                grafo.agregarTuberia(estaciones[origenIdx], estaciones[destinoIdx], peso);
            }
            vista.mostrarMensaje("Red aleatoria generada exitosamente.");
        } catch (NumberFormatException e) {
            vista.mostrarMensaje("Error: Ingrese números enteros válidos.");
        }
    }

    private void validarConexion() {
        if (grafo.getEstaciones().isEmpty()) {
            vista.mostrarMensaje("La red está vacía.");
            return;
        }
        boolean conectado = AlgoritmosGrafos.ejecutarBFS(grafo);
        if (conectado) {
            vista.mostrarMensaje("Validación BFS: La red está completamente conectada.");
        } else {
            vista.mostrarMensaje(
                    "Validación BFS: La red NO está conectada en su totalidad (existen componentes aislados).");
        }
    }

    private void optimizarRed() {
        if (grafo.getEstaciones().isEmpty()) {
            vista.mostrarMensaje("La red está vacía. No se puede optimizar.");
            return;
        }
        if (!AlgoritmosGrafos.ejecutarBFS(grafo)) {
            vista.mostrarMensaje(
                    "Advertencia: La red no está conectada. El MST (Prim) solo cubrirá el componente principal conectado al primer nodo.");
        }
        ResultadoPrim resultado = AlgoritmosGrafos.ejecutarPrim(grafo);
        vista.mostrarResultadosPrim(resultado, grafo);
    }
}
