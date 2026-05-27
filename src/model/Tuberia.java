package model;

/**
 * Representa la arista del grafo con su peso.
 */
public class Tuberia implements Comparable<Tuberia> {
    private EstacionAgua origen;
    private EstacionAgua destino;
    private double peso; // Costo de instalación o pérdida

    public Tuberia(EstacionAgua origen, EstacionAgua destino, double peso) {
        this.origen = origen;
        this.destino = destino;
        this.peso = peso;
    }

    public EstacionAgua getOrigen() { return origen; }
    public EstacionAgua getDestino() { return destino; }
    public double getPeso() { return peso; }

    @Override
    public int compareTo(Tuberia otra) {
        return Double.compare(this.peso, otra.peso);
    }

    @Override
    public String toString() {
        return origen.getNombre() + " <--> " + destino.getNombre() + " [Costo: " + peso + "]";
    }
}
