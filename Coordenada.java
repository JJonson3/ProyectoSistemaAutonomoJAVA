package com.mycompany.sistemanavegacion;

public class Coordenada {

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de tipos)
    // ======================================================================
    public int fila;
    public int columna;

    // ======================================================================
    //   CONSTRUCTOR PUENTE (Evita errores de instanciación en el Menú)
    // ======================================================================
    public Coordenada(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    // ======================================================================
    //   GETTERS REQUERIDOS (Evitan el colapso del código externo)
    // ======================================================================
    public int getFila() { return this.fila; }
    public int getColumna() { return this.columna; }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo PSeInt / C)
    // ======================================================================

    /**
     * Calcula la distancia Manhattan usando únicamente enteros primitivos.
     * Calcula el valor absoluto de forma manual mediante condicionales lógicos estrictos.
     */
    public static int calcularDistanciaManhattan(int f1, int c1, int f2, int c2) {
        int restaFilas = f1 - f2;
        int restaColumnas = c1 - c2;

        // Convertir restaFilas a valor absoluto manualmente (Estilo PSeInt)
        if (restaFilas < 0) {
            restaFilas = -restaFilas;
        }

        // Convertir restaColumnas a valor absoluto manualmente
        if (restaColumnas < 0) {
            restaColumnas = -restaColumnas;
        }

        return restaFilas + restaColumnas;
    }

    /**
     * Valida si un par ordenado se encuentra dentro de los límites de la matriz global.
     */
    public static boolean verificarLimitesMapa(int f, int c, int limiteFilas, int limiteColumnas) {
        return f >= 0 && f < limiteFilas && c >= 0 && c < limiteColumnas;
    }

    // ======================================================================
    //   PUENTES DE COMPATIBILIDAD CON MÉTODOS EXISTENTES
    // ======================================================================
    // Estas funciones redirigen la sintaxis de tus menús u objetos viejos hacia 
    // los procedimientos estáticos de arriba para garantizar la compilación.

    public int distanciaManhattan(Coordenada destino) {
        return calcularDistanciaManhattan(this.fila, this.columna, destino.fila, destino.columna);
    }

    public boolean esValida(int filas, int columnas) {
        return verificarLimitesMapa(this.fila, this.columna, filas, columnas);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Coordenada otra = (Coordenada) obj;
        return this.fila == otra.fila && this.columna == otra.columna;
    }

    @Override
    public int hashCode() {
        return 31 * fila + columna;
    }

    @Override
    public String toString() {
        return "(" + fila + ", " + columna + ")";
    }
}