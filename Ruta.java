package com.mycompany.sistemanavegacion;

import java.util.ArrayList;
import java.util.List;

public class Ruta {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN MATRICES GLOBALES (Estilo PSeInt)
    // ======================================================================
    // Mapeo lineal estático de las celdas asignadas al recorrido (Capacidad máxima 400 celdas)
    public static int[] rutaGlobalFilas = new int[400];
    public static int[] rutaGlobalColumnas = new int[400];
    public static int cantidadPasosGlobal = 0;
    public static double costoAcumuladoGlobal = 0.0;

    // ======================================================================
    //   ATRIBUTOS LOCALES COMPATIBLES (Evitan el colapso del simulador exterior)
    // ======================================================================
    public List<Nodo> nodosLocales;
    public double costoTotal;

    // ======================================================================
    //   CONSTRUCTOR PUENTE CORREGIDO (Conserva la memoria estática activa)
    // ======================================================================
    public Ruta() {
        this.nodosLocales = new ArrayList<>();
        this.costoTotal = 0.0;
        // Se quitó reiniciarRutaEstructurada() de aquí para evitar que 
        // la instanciación intermedia limpie los datos calculados por el A*.
    }

    /**
     * Constructor alternativo explícito para cuando el motor requiera 
     * limpiar de forma controlada y manual toda la memoria global estática.
     */
    public Ruta(boolean limpiarMemoriaGlobal) {
        this.nodosLocales = new ArrayList<>();
        this.costoTotal = 0.0;
        if (limpiarMemoriaGlobal) {
            reiniciarRutaEstructurada();
        }
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Lógica Secuencial Lineal)
    // ======================================================================

    public static void reiniciarRutaEstructurada() {
        cantidadPasosGlobal = 0;
        costoAcumuladoGlobal = 0.0;
        for (int i = 0; i < 400; i++) {
            rutaGlobalFilas[i] = -1;
            rutaGlobalColumnas[i] = -1;
        }
    }

    public static void registrarPasoEstructurado(int fila, int columna) {
        if (cantidadPasosGlobal < 400) {
            rutaGlobalFilas[cantidadPasosGlobal] = fila;
            rutaGlobalColumnas[cantidadPasosGlobal] = columna;
            cantidadPasosGlobal++;
        }
    }

    public static boolean verificarCeldaEnRuta(int fila, int columna) {
        for (int i = 0; i < cantidadPasosGlobal; i++) {
            if (rutaGlobalFilas[i] == fila && rutaGlobalColumnas[i] == columna) {
                return true;
            }
        }
        return false;
    }

    // ======================================================================
    //   PUENTES DE COMPATIBILIDAD EXTERNA (Evitan Errores de Compilación)
    // ======================================================================

    public void agregar(Nodo nodo) {
        if (nodo != null) {
            this.nodosLocales.add(nodo);
            registrarPasoEstructurado(nodo.getFila(), nodo.getColumna());
        }
    }

    public void setNodos(List<Nodo> listaNodos) {
        this.nodosLocales.clear();
        reiniciarRutaEstructurada();
        if (listaNodos != null) {
            this.nodosLocales.addAll(listaNodos);
            for (Nodo n : listaNodos) {
                registrarPasoEstructurado(n.getFila(), n.getColumna());
            }
        }
    }

    public int getTotalPasos() {
        return cantidadPasosGlobal;
    }

    public boolean estaVacia() {
        return cantidadPasosGlobal == 0;
    }

    public boolean contiene(Coordenada posicion) {
        if (posicion == null) return false;
        return verificarCeldaEnRuta(posicion.getFila(), posicion.getColumna());
    }

    public Nodo obtenerNodo(int indice) {
        if (indice < 0 || indice >= nodosLocales.size()) {
            // Emulación de recuperación por matriz estática global si falla la colección local
            if (indice >= 0 && indice < cantidadPasosGlobal) {
                Coordenada coord = new Coordenada(rutaGlobalFilas[indice], rutaGlobalColumnas[indice]);
                Nodo virtual = new Nodo(coord);
                virtual.setTerreno(Mapa.mapaTerrenos[coord.getFila()][coord.getColumna()]);
                virtual.setObstaculo(Mapa.mapaObstaculos[coord.getFila()][coord.getColumna()]);
                return virtual;
            }
            return null;
        }
        return nodosLocales.get(indice);
    }

    public List<Nodo> getNodos() {
        return this.nodosLocales;
    }

    public double getCostoTotal() {
        return costoAcumuladoGlobal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
        costoAcumuladoGlobal = costoTotal;
    }

    // ======================================================================
    //   REPRESENTACIÓN EN TEXTO FORMATO PROCEDIMENTAL
    // ======================================================================
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Ruta (").append(cantidadPasosGlobal).append(" pasos, costo total: ")
          .append(String.format("%.2f", costoAcumuladoGlobal)).append("):\n");
        
        for (int i = 0; i < cantidadPasosGlobal; i++) {
            int f = rutaGlobalFilas[i];
            int c = rutaGlobalColumnas[i];
            sb.append("  Paso ").append(i + 1).append(": (").append(f).append(", ").append(c).append(")");
            
            // Extracción directa de las matrices estáticas del Mapa global
            if (Mapa.mapaTerrenos[f][c] != null) {
                sb.append(" [").append(Mapa.mapaTerrenos[f][c].getNombre()).append("]");
            }
            if (Mapa.mapaObstaculos[f][c] != null && Mapa.mapaObstaculos[f][c] != TipoObstaculo.NINGUNO) {
                sb.append(" (").append(Mapa.mapaObstaculos[f][c].getNombre()).append(")");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}