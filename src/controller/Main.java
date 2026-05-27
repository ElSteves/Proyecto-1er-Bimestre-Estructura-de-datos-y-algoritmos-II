package controller;

import view.ConsolaVista;

/**
 * Clase principal que inicializa el patrón Arquitectónico MVC.
 */
public class Main {
    public static void main(String[] args) {
        ConsolaVista vista = new ConsolaVista();
        GestorRedAgua gestor = new GestorRedAgua(vista);
        
        // Iniciar el flujo de la aplicación
        gestor.iniciar();
    }
}
