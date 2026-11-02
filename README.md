# Proyecto-UrbanRoute

Aplicación en Java, con interfaz gráfica, que modela una red de
transporte urbano como un *grafo ponderado*. Permite cargar la red desde un
archivo CSV, modificarla y analizarla.

Proyecto de la materia *Estructuras de Datos* (4.º trimestre) - Universidad Metropolitana.

## Integrantes

| Nombre | Usuario de GitHub |
|---|---|
| [Cesar Maldonado] | [@mcesar333] |
| [Maria Pena] | [@mafepena] |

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

## Formato del archivo CSV

## Documentación

## Estado
En desarrollo.