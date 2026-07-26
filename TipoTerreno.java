package com.mycompany.sistemanavegacion;

public class TipoTerreno {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN VECTORES PARALELOS (Estilo PSeInt)
    // ======================================================================
    // Almacenamiento indexado en memoria estática fija
    public static final String[] nombresTerrenos    = {"Calle Normal", "Avenida", "Zona Escolar", "Terreno Dificil", "Calle Rapida", "Calle Lenta"};
    public static final double[] costosMovimientos   = {1.0, 0.8, 1.8, 2.5, 0.5, 1.5};
    public static final char[] caracteresSimbolos    = {'.', 'A', 'Z', 'D', 'R', 'L'};
    public static final double[] consumosBaterias     = {1.0, 0.9, 1.2, 2.0, 0.7, 1.5};

    // Objetos estáticos emulados para conservar compatibilidad con el resto de clases
    public static final TipoTerreno CALLE_NORMAL = new TipoTerreno(0);
    public static final TipoTerreno AVENIDA = new TipoTerreno(1);
    public static final TipoTerreno ZONA_ESCOLAR = new TipoTerreno(2);
    public static final TipoTerreno TERRENO_DIFICIL = new TipoTerreno(3);
    public static final TipoTerreno CALLE_RAPIDA = new TipoTerreno(4);
    public static final TipoTerreno CALLE_LENTA = new TipoTerreno(5);

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de firma)
    // ======================================================================
    public int idInterno;
    public String nombre;
    public double costoMovimiento;
    public char simbolo;
    public double consumoBateria;

    // ======================================================================
    //   CONSTRUCTOR PUENTE
    // ======================================================================
    private TipoTerreno(int indice) {
        this.idInterno = indice;
        this.nombre = nombresTerrenos[indice];
        this.costoMovimiento = costosMovimientos[indice];
        this.simbolo = caracteresSimbolos[indice];
        this.consumoBateria = consumosBaterias[indice];
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial Puro)
    // ======================================================================

    /**
     * Reemplaza el método nativo del enum para simular el listado indexado de 
     * todas las constantes disponibles en las mallas de memoria globales.
     */
    @SuppressWarnings("unused")
    public static TipoTerreno[] values() {
        return new TipoTerreno[]{CALLE_NORMAL, AVENIDA, ZONA_ESCOLAR, TERRENO_DIFICIL, CALLE_RAPIDA, CALLE_LENTA};
    }

    // ======================================================================
    //   MÉTODOS PUENTE DE RETORNO (Compatibilidad de Interfaz Exterior)
    // ======================================================================
    public String getNombre() { return this.nombre; }
    public double getCostoMovimiento() { return this.costoMovimiento; }
    public char getSimbolo() { return this.simbolo; }
    public double getConsumoBateria() { return this.consumoBateria; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TipoTerreno otro = (TipoTerreno) obj;
        return this.idInterno == otro.idInterno;
    }

    @Override
    public int hashCode() {
        return this.idInterno;
    }

    @Override
    public String toString() {
        return this.nombre + " (costo: " + this.costoMovimiento + ")";
    }
}