/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

import java.io.IOException;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell
 */
public class InterfazGrafica {

    public void cargarArchivoInicial(String ruta) {
        try {
            gestor.cargarArchivo(ruta);
            refrescar();
            avisarErroresDeCarga();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "No se pudo leer el archivo maestro:\n" + ruta + "\n\nPuedes abrir otro desde Archivo > Abrir.",
                    "Archivo no encontrado", JOptionPane.WARNING_MESSAGE);
            refrescar();
        }
    }

}
S