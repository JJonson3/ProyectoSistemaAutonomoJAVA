package com.mycompany.sistemanavegacion;

public class TipoObstaculo {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN VECTORES PARALELOS (Estilo PSeInt)
    // ======================================================================
    // Almacenamiento indexado en memoria fija (Índice asignado a cada tipo)
    public static final String[] nombresObstaculos = {
        "Libre", "Calle Cerrada", "Semaforo", "Trafico", "Peaton", 
        "Accidente", "Obra en Construccion", "Hospital", 
        "Estacion de Policia", "Estacion de Bomberos", "Estacion de Carga"
    };

    public static final double[] costosAdicionales     = {0.0, -1.0, 2.0, 3.0, 1.5, 4.0, -1.0, 0.5, 0.5, 0.5, 0.0};
    public static final boolean[] estadosTransitables  = {true, false, true, true, true, true, false, true, true, true, true};
    public static final char[] caracteresSimbolos      = {'.', '#', 'F', 'T', 'P', 'X', 'O', 'H', 'K', 'B', 'C'};
    public static final double[] penalizacionesSegurid = {0.0, 3.0, 0.5, 1.0, 1.5, 2.5, 2.0, 0.0, 0.0, 0.0, 0.0};

    // Objetos estáticos emulados indispensables para preservar la compatibilidad del compilador
    public static final TipoObstaculo NINGUNO = new TipoObstaculo(0);
    public static final TipoObstaculo CALLE_CERRADA = new TipoObstaculo(1);
    public static final TipoObstaculo SEMAFORO = new TipoObstaculo(2);
    public static final TipoObstaculo TRAFICO = new TipoObstaculo(3);
    public static final TipoObstaculo PEATON = new TipoObstaculo(4);
    public static final TipoObstaculo ACCIDENTE = new TipoObstaculo(5);
    public static final TipoObstaculo OBRA_CONSTRUCCION = new TipoObstaculo(6);
    public static final TipoObstaculo HOSPITAL = new TipoObstaculo(7);
    public static final TipoObstaculo ESTACION_POLICIA = new TipoObstaculo(8);
    public static final TipoObstaculo ESTACION_BOMBEROS = new TipoObstaculo(9);
    public static final TipoObstaculo ESTACION_CARGA = new TipoObstaculo(10);

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de firma)
    // ======================================================================
    public int idInterna;
    public String nombre;
    public double costoAdicional;
    public boolean transitable;
    public char simbolo;
    public double penalizacionSeguridad;

    // ======================================================================
    //   CONSTRUCTOR PUENTE
    // ======================================================================
    private TipoObstaculo(int indice) {
        this.idInterna = indice;
        this.nombre = nombresObstaculos[indice];
        this.costoAdicional = costosAdicionales[indice];
        this.transitable = estadosTransitables[indice];
        this.simbolo = caracteresSimbolos[indice];
        this.penalizacionSeguridad = penalizacionesSegurid[indice];
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial Puro)
    // ======================================================================

    /**
     * Reemplaza el método nativo del enum para simular el listado indexado de 
     * todas las constantes disponibles en las mallas de memoria globales.
     */
    @SuppressWarnings("unused")
    public static TipoObstaculo[] values() {
        return new TipoObstaculo[]{
            NINGUNO, CALLE_CERRADA, SEMAFORO, TRAFICO, PEATON, 
            ACCIDENTE, OBRA_CONSTRUCCION, HOSPITAL, ESTACION_POLICIA, 
            ESTACION_BOMBEROS, ESTACION_CARGA
        };
    }

    // ======================================================================
    //   MÉTODOS PUENTE DE RETORNO (Compatibilidad de Interfaz Exterior)
    // ======================================================================
    public String getNombre() { return this.nombre; }
    public double getCostoAdicional() { return this.costoAdicional; }
    public boolean isTransitable() { return this.transitable; }
    public char getSimbolo() { return this.simbolo; }
    public double getPenalizacionSeguridad() { return this.penalizacionSeguridad; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TipoObstaculo otra = (TipoObstaculo) obj;
        return this.idInterna == otra.idInterna;
    }

    @Override
    public int hashCode() {
        return this.idInterna;
    }

    @Override
    public String toString() {
        return this.nombre;
    }
}