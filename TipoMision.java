package com.mycompany.sistemanavegacion;

public class TipoMision {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN VECTORES PARALELOS (Estilo PSeInt)
    // ======================================================================
    // Almacenamiento indexado en memoria fija (Índice = Código de misión - 1)
    public static final String[] nombresMisiones = {
        "Transporte Normal",
        "Emergencia Medica",
        "Incendio",
        "Operativo Policial",
        "Entrega de Paquetes"
    };

    public static final double[] multiplicadoresHeuristica = {1.0, 2.0, 1.5, 1.8, 0.8};
    public static final double[] multiplicadoresCosto      = {1.0, 0.6, 0.8, 0.7, 1.3};
    public static final double[] toleranciasRiesgo         = {1.0, 1.5, 0.7, 1.3, 0.9};

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de firma)
    // ======================================================================
    public int codigo;
    public String nombre;
    public double multiplicadorHeuristica;
    public double multiplicadorCosto;
    public double toleranciaRiesgo;

    // ======================================================================
    //   CONSTRUCTOR PUENTE
    // ======================================================================
    public TipoMision(int codigo, String nombre, double multiplicadorHeuristica,
                      double multiplicadorCosto, double toleranciaRiesgo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.multiplicadorHeuristica = multiplicadorHeuristica;
        this.multiplicadorCosto = multiplicadorCosto;
        this.toleranciaRiesgo = toleranciaRiesgo;
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial Puro)
    // ======================================================================

    /**
     * Mapea un TipoMision extrayendo los datos directamente de los arreglos globales
     * basándose en su ID numérica de entrada.
     */
    @SuppressWarnings("unused")
    public static TipoMision desdeCodigo(int codigo) {
        int indice = codigo - 1;

        // Validación procedimental de límites (Por defecto retorna Transporte Normal índice 0)
        if (indice < 0 || indice >= 5) {
            indice = 0;
        }

        return new TipoMision(
            (indice + 1),
            nombresMisiones[indice],
            multiplicadoresHeuristica[indice],
            multiplicadoresCosto[indice],
            toleranciasRiesgo[indice]
        );
    }

    /**
     * Reemplaza el método nativo del enum para simular un listado secuencial de opciones
     * que el bucle del menú pueda imprimir.
     */
    @SuppressWarnings("unused")
    public static TipoMision[] values() {
        TipoMision[] catalogoVirtual = new TipoMision[5];
        for (int i = 0; i < 5; i++) {
            catalogoVirtual[i] = desdeCodigo(i + 1);
        }
        return catalogoVirtual;
    }

    // ======================================================================
    //   MÉTODOS PUENTE DE RETORNO (Compatibilidad de Interfaz Exterior)
    // ======================================================================
    public int getCodigo() { return this.codigo; }
    public String getNombre() { return this.nombre; }
    public double getMultiplicadorHeuristica() { return this.multiplicadorHeuristica; }
    public double getMultiplicadorCosto() { return this.multiplicadorCosto; }
    public double getToleranciaRiesgo() { return this.toleranciaRiesgo; }

    @Override
    public String toString() {
        return this.codigo + ". " + this.nombre;
    }
}