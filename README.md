# Proyecto-UrbanRoute

Aplicación en Java, con interfaz gráfica, que modela una red de
transporte urbano como un *grafo ponderado*. Permite cargar la red desde un
archivo CSV, modificarla y analizarla.

Proyecto de la materia *Estructuras de Datos* (4.º trimestre) - Universidad Metropolitana.

## Integrantes

| Nombre | Usuario de GitHub |
|---|---|
| Cesar Maldonado | @mcesar333 |
| Maria Pena | @mafepena |

## Enlace de GitHub
https://github.com/mafepena/Proyecto-UrbanRoute

## Objetivo

Representar las estaciones y conexiones de una red de transporte y dar respuesta a:

- ¿Qué subredes quedan aisladas unas de otras?
- ¿Cuál es la ruta de menor tiempo entre dos estaciones?
- ¿Cuáles son las estaciones más importantes (hubs)?

## Funcionalidades

- Cargar y guardar la red en un archivo CSV (con selector de archivos).
- Agregar y eliminar estaciones; agregar conexiones.
- Mostrar el grafo en pantalla, con colores distintos por subred.
- Detectar subredes (BFS/DFS).
- Calcular la ruta de menor tiempo (Dijkstra).
- Identificar hubs por centralidad de grado.

## Estructuras de datos propias

- Lista enlazada (Nodo, Lista), Cola y Pila.
- Grafo con lista de adyacencia.
- Tabla hash con encadenamiento separado.

## Tecnologías

- Java
- NetBeans (proyecto Ant)
- Swing / GraphStream (solo para dibujar el grafo)

## Cómo ejecutarlo

1. Abrir NetBeans y elegir **File → Open Project**, seleccionar la carpeta
   `Proyecto-UrbanRoute`.
2. Verificar que en **Libraries** aparezcan `gs-core-2.0.jar` y
   `gs-ui-swing-2.0.jar` (están en la carpeta `lib/`).
3. Ejecutar con **Run Project**. La clase principal es
   `proyecto.urbanroute.UrbanRoute`.
4. Al iniciar se carga automáticamente `data/red_maestra.csv`. Para usar otra
   red: menú **Archivo → Abrir** y elegir un archivo `.csv`.

Uso básico:

| Botón | Qué hace |
|---|---|
| Mostrar SubRedes | Lista las subredes y las muestra de colores distintos |
| Calcular Ruta | Calcula la ruta más rápida entre el origen y el destino elegidos |
| Identificar Hubs | Muestra las estaciones con más conexiones |
| Modificar Red | Abre la ventana para agregar o eliminar estaciones y conexiones |
| Limpiar Grafo | Quita los resaltados |

Menú **Archivo**: Abrir, Guardar, Guardar Como... y Salir.

## Formato del archivo CSV
El archivo tiene dos bloques separados por una línea en blanco. Primero las
estaciones y después las conexiones:

ID_Estacion,Nombre,Linea,Zona,Capacidad_Pasajeros_Hora
S01,Plaza Central,Linea 1,Centro,1200
S02,Mercado,Linea 1,Centro,800

Estacion_Origen,Estacion_Destino,Tiempo_Minutos
S01,S02,4

- El tiempo de cada conexión es mayor que cero y la conexión funciona en ambos sentidos.
- Las líneas con datos inválidos se ignoran y el programa avisa cuáles fueron.
- Archivos de ejemplo: `data/red_maestra.csv` y `data/metro_caracas.csv`.

## Documentación

- **Javadoc:** en NetBeans, **Run → Generate Javadoc**. Queda en `dist/javadoc/`.
- **Diagrama de clases:** `docs/diagrama_clases.png`.
