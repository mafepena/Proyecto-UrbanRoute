/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/**
 *
 * @author Grupo 1-J
 */
public class IdentificadorHubs {
   
    public int obtenerGrado(Estacion estacion) {
        return (estacion == null) ? 0 : estacion.getCantEnlaces();
    }
}
