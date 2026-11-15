/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto.urbanroute;
/**
 * se importan todas las librerias a utilizar.
 */
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
/**
 * Lee y escribe la red de transporte en un archivo CSV.
 * ID_Estacion,Nombre,Linea,Zona,Capacidad_Pasajeros_Hora
 * ...
 * Estacion_Origen,Estacion_Destino,Tiempo_Minutos
 * Si el archivo no trae el bloque de estaciones, estas se crean a partir de los nombres que
 * aparecen en las conexiones.
 * Al cargar se validan los datos: las líneas con errores no se cargan, pero no
 * detienen la lectura; se guardan en un reporte que la interfaz puede mostrar.
 *
 * @author Grupo 1-J
 * @version 2.0
 */
public class GestorArchivo {

    //Texto con los problemas encontrados en la última carga
    private String archRechazadas = "";

    //Cantidad de líneas rechazadas en la última carga.
    private int cantRechazadas = 0;

    /**
     * Carga una red desde un archivo CSV.
     *
     * @param ruta ruta del archivo
     * @return la red construida con las líneas válidas
     * @throws IOException si el archivo no existe o no se puede leer
     */
    
    public RedTransporte cargarArchivo(String ruta) throws IOException {
        String[] rutas = new String[1];
        rutas[0] = ruta;
        return cargarArchivos(rutas);
    }    
    
    public RedTransporte cargarArchivos(String[] ruta) throws IOException {
        archRechazadas = "";
        cantRechazadas = 0;
        String[] lineas = juntarArchivos(ruta);
        RedTransporte red = new RedTransporte();
        int modo = 0;
        boolean hayEstaciones = false;
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (!linea.isEmpty() && !linea.startsWith("#")) {
                if (esEncabezadoEstaciones(linea)) {
                    modo = 1;
                    hayEstaciones = true;
                } else if (esEncabezadoConexiones(linea)) {
                    modo = 2;
                } else if (modo == 1) {
                    procesarEstacion(red, linea, i + 1);
                }
            }
        }
        modo = 0;
        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            if (!linea.isEmpty() && !linea.startsWith("#")) {
                if (esEncabezadoEstaciones(linea)) {
                    modo = 1;
                } else if (esEncabezadoConexiones(linea)) {
                    modo = 2;
                } else if (modo == 2) {
                    procesarConexion(red, linea, i + 1, !hayEstaciones);
                } else if (modo == 0) {
                    guardarRechazadas(i + 1, "la línea está antes de un encabezado de estaciones o de conexiones");
                }
            }
        }
        return red;
    }

    /**
     * Une las líneas de varios archivos en un solo arreglo, con una línea en blanco entre uno y otro.
     * @param rutas rutas de los archivos
     * @return todas las líneas
     * @throws IOException si algún archivo no se puede leer
     */
    private String[] juntarArchivos(String[] rutas) throws IOException {
        String[][] rutasArchivo = new String[rutas.length][];
        int cant = 0;
        int j = 0;
        while (j < rutas.length) {
            rutasArchivo[j] = leerLineas(rutas[j]);
            cant = cant + rutasArchivo[j].length + 1; // +1 por la línea en blanco entre archivos
            j++;
        }
        String[] totalRutas = new String[cant];
        int posi = 0;
        j = 0;
        while (j < rutas.length) {
            int i = 0;
            while (i < rutasArchivo[j].length) {
                totalRutas[posi] = rutasArchivo[j][i];
                posi++;
                i++;
            }
            totalRutas[posi] = "";
            posi++;
            j++;
        }
        return totalRutas;
    }    

    /**
     * Separa una línea por punto y coma si lo tiene; si no, por coma.
     *
     * @param linea línea limpia
     * @return los campos de la línea
     */
    private String[] separar(String linea) {
        if (linea.contains(";")){
            return linea.split(";", -1);
        }else{
            return linea.split(",", -1);
        }
            
    }

    /**
     * Indica si la línea es el encabezado del bloque de estaciones.
     *
     * @param linea línea limpia
     * @return {@code true} si empieza con ID_Estacion
     */
    private boolean esEncabezadoEstaciones(String linea) {
        return linea.toLowerCase().contains("id_estacion");
    }

    /**
     * Indica si la línea es el encabezado del bloque de conexiones.
     *
     * @param linea línea limpia
     * @return {@code true} si empieza con Estacion_Origen
     */
    private boolean esEncabezadoConexiones(String linea) {
        return linea.toLowerCase().contains("estacion_origen");
    }

    /**
     * Guarda la red en un archivo CSV con el mismo formato que {@link #cargarArchivo(String)}.
     *
     * @param red  red a guardar
     * @param ruta ruta del archivo de destino
     * @throws IOException si no se puede escribir el archivo
     */
    public void guardarRed(RedTransporte red, String ruta) throws IOException {
        PrintWriter archivo = new PrintWriter(new FileWriter(ruta, StandardCharsets.UTF_8));
        Estacion[] estaciones = red.obtenerEstaciones();

        // guarda las estaciones
        archivo.println("ID_Estacion,Nombre,Linea,Zona,Capacidad_Pasajeros_Hora");
        for (int i = 0; i < estaciones.length; i++) {
            Estacion estacion = estaciones[i];
            archivo.println(campo(estacion.getId()) + "," + campo(estacion.getNombre()) + "," + campo(estacion.getLinea())
                    + "," + campo(estacion.getZona()) + "," + estacion.getCapacidad());
        }
        archivo.println(); 

        // guarda las conexiones. Cada una está guardada en las dos estaciones
        archivo.println("Estacion_Origen,Estacion_Destino,Tiempo_Minutos");
        for (int i = 0; i < estaciones.length; i++) {
            Enlace[] enlaces = estaciones[i].getConexiones().arregloEnlaces();
            for (int k = 0; k < enlaces.length; k++) {
                String idA = estaciones[i].getId();
                String idB = enlaces[k].getDestino().getId();
                if (idA.compareTo(idB) < 0) {
                    double tiempo = enlaces[k].getTiempo();
                    String texto;
                    if(tiempo == (int) tiempo){
                       texto = String.valueOf((int) tiempo);
                    }else{
                        texto = String.valueOf(tiempo);
                    }
                    archivo.println(campo(idA) + "," + campo(idB) + "," + texto);
                }
            }
        }

        boolean huboError = archivo.checkError();
        archivo.close();
        if (huboError) {
            throw new IOException("No se pudo escribir el archivo.");
        }
    }

    /**
     * Prepara un texto para escribirlo en el CSV: una coma dentro del texto se cambia por
     * un espacio para no romper las columnas.
     *
     * @param texto texto original
     * @return texto sin comas
     */
    private String campo(String texto) {
        return texto.replace(',', ' ');
    }

    /** @return texto con las lineas con los errores (vacío si no hubo) */
    public String getReporte() {
        return archRechazadas;
    }

    /** @return cantidad de líneas rechazadas */
    public int getLineasRechazadas() {
        return cantRechazadas;
    }

    /**
     * Lee todas las líneas del archivo en un arreglo. Se lee el archivo dos veces:
     * la primera para contar las líneas y la segunda para guardarlas en un arreglo
     * del tamaño exacto.
     *
     * @param ruta ruta del archivo
     * @return líneas del archivo
     * @throws IOException si falla la lectura
     */
    private String[] leerLineas(String ruta) throws IOException {
        // cuenta la cantidad de líneas tiene el archivo
        int total = 0;
        BufferedReader archivo = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8));
        String linea = archivo.readLine();
        while (linea != null) {
            total++;
            linea = archivo.readLine();
        }
        archivo.close();

        // crear el arreglo del tamaño justo de la cantidad de lineas que tiene el archivo.
        String[] lineas = new String[total];
        archivo = new BufferedReader(new FileReader(ruta, StandardCharsets.UTF_8));
        for (int i = 0; i < total; i++) {
            lineas[i] = archivo.readLine();
        }
        archivo.close();

        return lineas;
    }

    /**
     * Valida y agrega una estación.
     *
     * @param red   red donde se agrega
     * @param linea línea del CSV
     * @param nro   número de línea 
     */
    private void procesarEstacion(RedTransporte red, String linea, int nro) {
        String[] campos = separar(linea);
        if (campos.length != 5) {
            guardarRechazadas(nro, "una estación necesita 5 campos y tiene " + campos.length);
            return;
        }
        if (campos[0].trim().isEmpty() || campos[1].trim().isEmpty()) {
            guardarRechazadas(nro, "el id y el nombre no pueden estar vacíos");
            return;
        }
        int capacidad;
        try {
            capacidad = Integer.parseInt(campos[4].trim());
        } catch (NumberFormatException ex) {
            guardarRechazadas(nro, "la capacidad '" + campos[4] + "' no es un número entero");
            return;
        }
        if (capacidad < 0) {
            guardarRechazadas(nro, "la capacidad no puede ser negativa");
            return;
        }
        if (!red.agregarEstacion(new Estacion(campos[0], campos[1], campos[2], campos[3], capacidad))) {
            guardarRechazadas(nro, "el id '" + campos[0].trim() + "' está repetido");
        }
    }

    /**
     * Valida y agrega una conexión.
     *
     * @param red   red donde se agrega
     * @param linea línea del CSV
     * @param nro   número de línea (para el reporte)
     * @param crearEstaciones si es {@code true}, las estaciones que no existen se crean
     *                        (solo cuando el archivo no trae bloque de estaciones)
     */
    private void procesarConexion(RedTransporte red, String linea, int nro, boolean crearEstaciones) {
        String[] campos = separar(linea);
        if (campos.length != 3) {
            guardarRechazadas(nro, "una conexión necesita 3 campos y tiene " + campos.length);
            return;
        }
        double tiempo;
        try {
            tiempo = Double.parseDouble(campos[2].trim().replace(',', '.'));
        } catch (NumberFormatException ex) {
            guardarRechazadas(nro, "el tiempo '" + campos[2] + "' no es un número");
            return;
        }
        if (tiempo <= 0) {
            guardarRechazadas(nro, "el tiempo debe ser mayor que cero");
            return;
        }
        String origen = campos[0].trim();
        String destino = campos[1].trim();
        if (crearEstaciones && !origen.isEmpty() && !destino.isEmpty()) {
            if (red.obtenerEstacion(origen) == null) {
                red.agregarEstacion(new Estacion(origen, origen, "", "", 0));
            }
            if (red.obtenerEstacion(destino) == null) {
                red.agregarEstacion(new Estacion(destino, destino, "", "", 0));
            }
        }
        if (red.obtenerEstacion(origen) == null || red.obtenerEstacion(destino) == null) {
            guardarRechazadas(nro, "la conexión usa una estación que no existe (" + origen + ", " + destino + ")");
            return;
        }
        if (origen.equals(destino)) {
            guardarRechazadas(nro, "una estación no puede conectarse consigo misma");
            return;
        }
        if (!red.agregarConexion(origen, destino, tiempo)) {
            guardarRechazadas(nro, "la conexión " + origen + " - " + destino + " está repetida");
        }
    }

    /**
     * Anota una línea rechazada en el reporte.
     *
     * @param nroLinea    número de línea
     * @param motivo explicación del error
     */
    private void guardarRechazadas(int nroLinea, String motivo) {
        cantRechazadas++;
        archRechazadas += "Línea " + nroLinea + ": " + motivo + "\n";
    }
}
