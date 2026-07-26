package com.mycompany.sistemanavegacion;

public class Mapa {

    // Dimensiones estáticas de la malla centralizada
    public static final int FILAS = 20;
    public static final int COLUMNAS = 20;

    // Matrices globales de estado de la simulación
    public static TipoTerreno[][] mapaTerrenos = new TipoTerreno[FILAS][COLUMNAS];
    public static TipoObstaculo[][] mapaObstaculos = new TipoObstaculo[FILAS][COLUMNAS];

    // Constructor base
    public Mapa() {
        // Inicialización procedimental si se requiere
    }

    // ======================================================================
    //   MÉTODO CORREGIDO: GENERACIÓN DE TERRENOS Y OBSTÁCULOS
    // ======================================================================
    public void generarMapa() {
        // 1. Inicialización limpia de las mallas
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                mapaTerrenos[f][c] = null; 
                mapaObstaculos[f][c] = TipoObstaculo.NINGUNO; 
            }
        }

        // 2. Lógica procedimental de distribución de obstáculos aleatorios
        java.util.Random rand = new java.util.Random();
        for (int f = 0; f < FILAS; f++) {
            for (int c = 0; c < COLUMNAS; c++) {
                double probabilidad = rand.nextDouble();

                // Distribución controlada de obstáculos en la malla 20x20
                if (probabilidad < 0.12) { 
                    mapaObstaculos[f][c] = TipoObstaculo.CALLE_CERRADA;
                } else if (probabilidad < 0.17) { 
                    mapaObstaculos[f][c] = TipoObstaculo.OBRA_CONSTRUCCION;
                } else if (probabilidad < 0.22) { 
                    mapaObstaculos[f][c] = TipoObstaculo.SEMAFORO;
                } else if (probabilidad < 0.25) { 
                    mapaObstaculos[f][c] = TipoObstaculo.PEATON;
                }
            }
        }
    }

    public void asegurarAccesibilidad(Coordenada inicio, Coordenada destino) {
        if (inicio != null && destino != null) {
            mapaObstaculos[inicio.getFila()][inicio.getColumna()] = TipoObstaculo.NINGUNO;
            mapaObstaculos[destino.getFila()][destino.getColumna()] = TipoObstaculo.NINGUNO;
        }
    }

    // ======================================================================
    //   MÉTODO CORREGIDO: IMPRESIÓN MULTI-MAPA CON ESPACIADO ANCHO
    // ======================================================================
    public void mostrar(Coordenada inicio, Coordenada destino, Ruta rutaActiva, String tituloMapa) {
        System.out.println("\n" + tituloMapa);
        
        // 1. IMPRESIÓN DE LA CABECERA (Índices de columnas alineados simétricamente)
        System.out.print("     "); 
        for (int c = 0; c < COLUMNAS; c++) {
            System.out.printf("%2d ", c); 
        }
        System.out.println();

        System.out.println("   +------------------------------------------------------------+");

        // 2. IMPRESIÓN DE FILAS CON ESPACIADO ENTRE CARACTERES
        for (int f = 0; f < FILAS; f++) {
            System.out.printf("%2d | ", f); 

            for (int c = 0; c < COLUMNAS; c++) {
                char simboloCelda = '.';

                if (inicio != null && f == inicio.getFila() && c == inicio.getColumna()) {
                    simboloCelda = 'S';
                } else if (destino != null && f == destino.getFila() && c == destino.getColumna()) {
                    simboloCelda = 'E';
                } else if (comprobarPasoMatriz(f, c)) { // CORREGIDO: Nombre de la función con 's'
                    simboloCelda = '*';
                } else {
                    if (mapaObstaculos[f][c] != null && mapaObstaculos[f][c] != TipoObstaculo.NINGUNO) {
                        simboloCelda = mapaObstaculos[f][c].getSimbolo();
                    } else if (mapaTerrenos[f][c] != null) {
                        simboloCelda = mapaTerrenos[f][c].getSimbolo();
                    }
                }

                System.out.print(simboloCelda + "  "); 
            }
            System.out.println("|");
        }

        System.out.println("   +------------------------------------------------------------+");
    }

    // ======================================================================
    //   FUNCIÓN AUXILIAR CORREGIDA: VERIFICACIÓN PROCEDIMENTAL
    // ======================================================================
    private static boolean comprobarPasoMatriz(int f, int c) { // CORREGIDO: Cambiado de comprobarPaoMatriz
        for (int i = 0; i < Ruta.cantidadPasosGlobal; i++) {
            if (Ruta.rutaGlobalFilas[i] == f && Ruta.rutaGlobalColumnas[i] == c) {
                return true;
            }
        }
        return false;
    }

    public void mostrarLeyenda() {
        // (Tu leyenda de consola actual)
    }
}