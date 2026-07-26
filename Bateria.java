package com.mycompany.sistemanavegacion;

public class Bateria {

    // ======================================================================
    //   VARIABLES GLOBALES ESTÁTICAS (Estado de Energía Centralizado)
    // ======================================================================
    public static double cargaActual = 100.0;
    public static double capacidadMaxima = 100.0;
    public static double consumoTotal = 0.0;
    public static int recargas = 0;

    // ======================================================================
    //   CONSTRUCTORES PUENTE (Para compatibilidad con llamadas POO previas)
    // ======================================================================
    public Bateria() {
        inicializarBateriaEstructurada(100.0);
    }

    public Bateria(double capacidad) {
        inicializarBateriaEstructurada(capacidad);
    }

    // ======================================================================
    //   LÓGICA PROCEDIMENTAL PURA (Estilo Secuencial PSeInt)
    // ======================================================================

    public static void inicializarBateriaEstructurada(double capacidad) {
        capacidadMaxima = capacidad;
        cargaActual = capacidad;
        consumoTotal = 0.0;
        recargas = 0;
    }

    public static void consumir(double cantidad) {
        cargaActual -= cantidad;
        consumoTotal += cantidad;
        if (cargaActual < 0.0) {
            cargaActual = 0.0;
        }
    }

    public static void recargar() {
        cargaActual = capacidadMaxima;
        recargas++;
    }

    public static boolean esBaja() {
        // Alerta activada cuando la energía cae por debajo del 25%
        return (cargaActual / capacidadMaxima) * 100.0 < 25.0;
    }

    public static double getPorcentaje() {
        if (capacidadMaxima <= 0) return 0.0;
        return (cargaActual / capacidadMaxima) * 100.0;
    }

    // ======================================================================
    //   PUENTES DE SINTAXIS EXTERNA (Evitan colapar métodos delegados)
    // ======================================================================
    
    public double getConsumoTotal() {
        return consumoTotal;
    }

    public int getRecargas() {
        return recargas;
    }

    @Override
    public String toString() {
        return "Bateria: " + String.format("%.1f%%", getPorcentaje()) + " [Consumido: " + String.format("%.1f", consumoTotal) + " u]";
    }
}