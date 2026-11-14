/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;

/** 
 * Identifica las estaciones neurálgicas (hubs) de la red mediante la
 * centralidad de grado: una estación es más importante mientras más
 * conexiones tenga.
 *
 * 
 * @author Grupo 1-J
 */
public class IdentificadorHubs {
   
    /**
     * Devuelve las estaciones con mayor número de conexiones.
     * Si hay empate en el último lugar, se incluyen todas las empatadas.
     *
     * @param red      red de transporte
     * @param cantidad cuántos hubs se quieren como mínimo (si es menor que 1 se usa 1)
     * @return estaciones ordenadas de mayor a menor grado (desempata por id);
     *         arreglo vacío si la red no tiene estaciones
     */
    public Estacion[] identificar(RedTransporte red, int cantidad) {
        Estacion[] orden = red.obtenerEstaciones();
        int n = orden.length;
        if (n == 0) {
            return new Estacion[0];
        }
        if (cantidad < 1) {
            cantidad = 1;
        }
        /** Ordenamiento por inserción: mayor grado primero; ya vienen ordenadas por id.*/
        for (int i = 1; i < n; i++) {
            Estacion clave = orden[i];
            int j = i - 1;
            while (j >= 0 && orden[j].getCantEnlaces() < clave.getCantEnlaces()) {
                orden[j + 1] = orden[j];
                j--;
            }
            orden[j + 1] = clave;
        }
        if (cantidad >= n) {
            return orden;
        }
        int limite = cantidad;
        int gradoCorte = orden[cantidad - 1].getCantEnlaces();
        while (limite < n && orden[limite].getCantEnlaces() == gradoCorte) {
            limite++;
        }
        Estacion[] resultado = new Estacion[limite];
        for (int i = 0; i < limite; i++) {
            resultado[i] = orden[i];
        }
        return resultado;
    }
}
