/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyecto.urbanroute;

import javax.swing.SwingUtilities;

/**
 *
 * @author Dell
 */
public class UrbanRoute {

    /** Ruta del archivo maestro que se carga al iniciar. */
    public static final String ARCHIVO_MAESTRO = "data/red_maestra.csv";

    /**
     * Inicia el programa.
     *
     * @param args opcional: ruta de otro archivo maestro
     */
    public static void main(String[] args) {
        final String ruta = args.length > 0 ? args[0] : ARCHIVO_MAESTRO;
        SwingUtilities.invokeLater(() -> {
            GestorRedTransporte gestor = new GestorRedTransporte();
            InterfazGrafica ventana = new InterfazGrafica(gestor);
            ventana.cargarArchivoInicial(ruta);
            ventana.setVisible(true);
        });
    }
}