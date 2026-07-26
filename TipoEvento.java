package com.mycompany.sistemanavegacion;

public class TipoEvento {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN VECTORES PARALELOS (Estilo PSeInt)
    // ======================================================================
    // Constantes fijas asignadas a la memoria del programa
    public static final String[] nombresDescripciones = {
        "Accidente en la via",
        "Peaton cruzando la calle",
        "Semaforo en rojo",
        "Lluvia intensa",
        "Trafico intenso",
        "Calle bloqueada"
    };

    public static final double[] costosAdicionales    = {5.0, 1.5, 2.0, 1.0, 3.5, 0.0};
    public static final double[] probabilidades       = {0.05, 0.10, 0.12, 0.04, 0.08, 0.03};
    public static final boolean[] requerimientosRecalc = {true, false, false, false, true, true};
    public static final boolean[] bloqueosCeldas       = {true, false, false, false, false, true};

    // Objetos estáticos emulados para no romper las asignaciones en el código existente
    public static final TipoEvento ACCIDENTE = new TipoEvento(0);
    public static final TipoEvento PEATON_CRUZANDO = new TipoEvento(1);
    public static final TipoEvento SEMAFORO_ROJO = new TipoEvento(2);
    public static final TipoEvento LLUVIA = new TipoEvento(3);
    public static final TipoEvento TRAFICO_INTENSO = new TipoEvento(4);
    public static final TipoEvento CALLE_BLOQUEADA = new TipoEvento(5);

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de firma)
    // ======================================================================
    public int indiceInterno;
    public String descripcion;
    public double costoAdicional;
    public double probabilidad;
    public boolean requiereRecalculo;
    public boolean bloquea;

    // ======================================================================
    //   CONSTRUCTORES PUENTE
    // ======================================================================
    private TipoEvento(int indice) {
        this.indiceInterno = indice;
        this.descripcion = nombresDescripciones[indice];
        this.costoAdicional = costosAdicionales[indice];
        this.probabilidad = probabilidades[indice];
        this.requiereRecalculo = requerimientosRecalc[indice];
        this.bloquea = bloqueosCeldas[indice];
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial Puro)
    // ======================================================================

    /**
     * Mapeo estático secuencial para recuperar todos los elementos del catálogo
     * simulando el comportamiento del antiguo enum.
     */
    @SuppressWarnings("unused")
    public static TipoEvento[] values() {
        return new TipoEvento[]{ACCIDENTE, PEATON_CRUZANDO, SEMAFORO_ROJO, LLUVIA, TRAFICO_INTENSO, CALLE_BLOQUEADA};
    }

    // ======================================================================
    //   MÉTODOS PUENTE DE RETORNO (Compatibilidad de Interfaz Exterior)
    // ======================================================================
    public String getDescripcion() { return this.descripcion; }
    public double getCostoAdicional() { return this.costoAdicional; }
    public double getProbabilidad() { return this.probabilidad; }
    public boolean isRequiereRecalculo() { return this.requiereRecalculo; }
    public boolean isBloquea() { return this.bloquea; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TipoEvento otro = (TipoEvento) obj;
        return this.indiceInterno == otro.indiceInterno;
    }

    @Override
    public int hashCode() {
        return this.indiceInterno;
    }

    @Override
    public String toString() {
        return this.descripcion;
    }
}