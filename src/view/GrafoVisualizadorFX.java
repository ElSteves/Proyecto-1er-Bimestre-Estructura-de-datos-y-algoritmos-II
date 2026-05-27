package view;

import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.effect.DropShadow;
import model.EstacionAgua;
import model.GrafoPonderado;
import model.Tuberia;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;

public class GrafoVisualizadorFX {
    private static boolean javaFxIniciado = false;

    public static void mostrarGrafo(GrafoPonderado grafo, String titulo) {
        lanzarVentana(grafo, null, titulo);
    }

    public static void mostrarComparativa(GrafoPonderado original, GrafoPonderado mst, String titulo) {
        lanzarVentana(original, mst, titulo);
    }

    private static void lanzarVentana(GrafoPonderado original, GrafoPonderado mst, String titulo) {
        if (!javaFxIniciado) {
            Platform.startup(() -> {
                Platform.setImplicitExit(false);
            });
            javaFxIniciado = true;
        }

        Platform.runLater(() -> {
            try {
                Stage stage = new Stage();
                stage.setTitle(titulo);

                Pane root = new Pane();
                // Fondo oscuro moderno
                root.setStyle("-fx-background-color: #2b2b2b;");

                List<EstacionAgua> estaciones = original.getEstaciones();
                if (estaciones.isEmpty()) {
                    Text emptyText = new Text(150, 150, "El grafo está vacío.");
                    emptyText.setFill(Color.WHITE);
                    root.getChildren().add(emptyText);
                } else {
                    dibujarGrafo(root, original, mst, estaciones);
                }

                Scene scene = new Scene(root, 800, 600);
                stage.setScene(scene);
                stage.show();
            } catch (Exception e) {
                System.out.println("Error al mostrar la ventana: " + e.getMessage());
            }
        });
    }

    private static void dibujarGrafo(Pane root, GrafoPonderado original, GrafoPonderado mst,
            List<EstacionAgua> estaciones) {
        int n = estaciones.size();
        double centerX = 400;
        double centerY = 300;
        double radius = 200;

        Map<EstacionAgua, double[]> posiciones = new HashMap<>();
        for (int i = 0; i < n; i++) {
            double angle = 2 * Math.PI * i / n;
            double x = centerX + radius * Math.cos(angle);
            double y = centerY + radius * Math.sin(angle);
            posiciones.put(estaciones.get(i), new double[] { x, y });
        }

        // Primero dibujar todas las aristas
        Set<String> aristasDibujadas = new HashSet<>();

        // Determinar qué aristas pertenecen al MST para colorearlas distinto
        Set<String> aristasMST = new HashSet<>();
        if (mst != null) {
            for (EstacionAgua e : mst.getEstaciones()) {
                for (Tuberia t : mst.getListaAdyacencia().get(e)) {
                    String id = e.getId().compareTo(t.getDestino().getId()) < 0
                            ? e.getId() + "-" + t.getDestino().getId()
                            : t.getDestino().getId() + "-" + e.getId();
                    aristasMST.add(id);
                }
            }
        }

        for (EstacionAgua origen : estaciones) {
            double[] posO = posiciones.get(origen);
            for (Tuberia t : original.getListaAdyacencia().get(origen)) {
                EstacionAgua destino = t.getDestino();
                String aristaId = origen.getId().compareTo(destino.getId()) < 0
                        ? origen.getId() + "-" + destino.getId()
                        : destino.getId() + "-" + origen.getId();

                if (!aristasDibujadas.contains(aristaId)) {
                    aristasDibujadas.add(aristaId);
                    double[] posD = posiciones.get(destino);

                    Line linea = new Line(posO[0], posO[1], posD[0], posD[1]);
                    boolean esOptima = mst != null && aristasMST.contains(aristaId);

                    if (esOptima) {
                        linea.setStroke(Color.SPRINGGREEN); // Color verde brillante
                        linea.setStrokeWidth(4);
                    } else if (mst != null) {
                        linea.setStroke(Color.web("#555555")); // Gris oscuro (descartada)
                        linea.setStrokeWidth(1.5);
                    } else {
                        linea.setStroke(Color.web("#888888")); // Gris claro (grafo normal)
                        linea.setStrokeWidth(2);
                    }

                    double midX = (posO[0] + posD[0]) / 2;
                    double midY = (posO[1] + posD[1]) / 2;
                    Text pesoText = new Text(midX, midY - 8, String.format("%.1f", t.getPeso()));
                    pesoText.setFill(esOptima ? Color.SPRINGGREEN : Color.web("#AAAAAA"));
                    pesoText.setFont(Font.font("Arial", FontWeight.BOLD, 12));

                    root.getChildren().addAll(linea, pesoText);
                }
            }
        }

        DropShadow shadow = new DropShadow();
        shadow.setRadius(5.0);
        shadow.setOffsetX(3.0);
        shadow.setOffsetY(3.0);
        shadow.setColor(Color.color(0, 0, 0, 0.5));

        for (EstacionAgua estacion : estaciones) {
            double[] pos = posiciones.get(estacion);
            Circle circulo = new Circle(pos[0], pos[1], 25, Color.web("#3498db"));
            circulo.setStroke(Color.web("#2980b9"));
            circulo.setStrokeWidth(3);
            circulo.setEffect(shadow);

            Text texto = new Text(pos[0] - 12, pos[1] + 5, estacion.getId());
            texto.setFill(Color.WHITE);
            texto.setFont(Font.font("Arial", FontWeight.BOLD, 14));

            // Interactividad
            circulo.setOnMouseEntered(e -> {
                circulo.setFill(Color.web("#1abc9c"));
                circulo.setRadius(28);
            });
            circulo.setOnMouseExited(e -> {
                circulo.setFill(Color.web("#3498db"));
                circulo.setRadius(25);
            });

            root.getChildren().addAll(circulo, texto);
        }
    }
}
