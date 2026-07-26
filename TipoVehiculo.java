package com.mycompany.sistemanavegacion;

public class TipoVehiculo {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN VECTORES PARALELOS (Estilo PSeInt)
    // ======================================================================
    // Almacenamiento indexado en memoria estática fija (Índice = Código - 1)
    public static final String[] nombresVehiculos        = {"Transporte Normal", "Ambulancia", "Bomberos", "Policia", "Vehiculo de Reparto"};
    public static final double[] velocidadesVehiculos     = {60.0, 120.0, 100.0, 110.0, 40.0};
    public static final double[] factoresConsumoBateria   = {1.0, 1.8, 2.0, 1.5, 0.6};
    public static final int[]    prioridadesTrafico       = {1, 5, 4, 4, 1};
    public static final double[] costosBasesMovimiento    = {1.0, 0.7, 0.8, 0.75, 1.5};
    public static final int[]    pesosHeuristicas         = {1, 3, 1, 2, 0};
    public static final boolean[] banderasEvitarObstaculos = {false, false, true, true, false};

    // Objetos estáticos emulados para conservar compatibilidad con el resto de clases
    public static final TipoVehiculo TRANSPORTE_NORMAL = new TipoVehiculo(1);
    public static final TipoVehiculo AMBULANCIA = new TipoVehiculo(2);
    public static final TipoVehiculo BOMBEROS = new TipoVehiculo(3);
    public static final TipoVehiculo POLICIA = new TipoVehiculo(4);
    public static final TipoVehiculo VEHICULO_REPARTO = new TipoVehiculo(5);

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de firma)
    // ======================================================================
    public int codigo;
    public String nombre;
    public double velocidad;
    public double consumoBateria;
    public int prioridad;
    public double costoPorMovimiento;
    public int pesoHeuristica;
    public boolean evitarObstaculosCercanos;

    // ======================================================================
    //   CONSTRUCTOR PUENTE
    // ======================================================================
    private TipoVehiculo(int codigo) {
        int indice = codigo - 1;
        this.codigo = codigo;
        this.nombre = nombresVehiculos[indice];
        this.velocidad = velocidadesVehiculos[indice];
        this.consumoBateria = factoresConsumoBateria[indice];
        this.prioridad = prioridadesTrafico[indice];
        this.costoPorMovimiento = costosBasesMovimiento[indice];
        this.pesoHeuristica = pesosHeuristicas[indice];
        this.evitarObstaculosCercanos = banderasEvitarObstaculos[indice];
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial Puro)
    // ======================================================================

    /**
     * Mapea un TipoVehiculo extrayendo los datos directamente de los arreglos globales
     * basándose en su ID numérica de entrada.
     */
    @SuppressWarnings("unused")
    public static TipoVehiculo desdeCodigo(int codigo) {
        int indice = codigo - 1;

        if (indice < 0 || indice >= 5) {
            return TRANSPORTE_NORMAL;
        }

        switch (codigo) {
            case 1: return TRANSPORTE_NORMAL;
            case 2: return AMBULANCIA;
            case 3: return BOMBEROS;
            case 4: return POLICIA;
            case 5: return VEHICULO_REPARTO;
            default: return TRANSPORTE_NORMAL;
        }
    }

    /**
     * Reemplaza el método nativo del enum para simular un listado secuencial de opciones
     * que el bucle del menú pueda imprimir.
     */
    @SuppressWarnings("unused")
    public static TipoVehiculo[] values() {
        return new TipoVehiculo[]{TRANSPORTE_NORMAL, AMBULANCIA, BOMBEROS, POLICIA, VEHICULO_REPARTO};
    }

    // ======================================================================
    //   MÉTODOS PUENTE DE RETORNO (Compatibilidad de Interfaz Exterior)
    // ======================================================================
    public int getCodigo() { return this.codigo; }
    public String getNombre() { return this.nombre; }
    public double getVelocidad() { return this.velocidad; }
    public double getConsumoBateria() { return this.consumoBateria; }
    public int getPrioridad() { return this.prioridad; }
    public double getCostoPorMovimiento() { return this.costoPorMovimiento; }
    public int getPesoHeuristica() { return this.pesoHeuristica; }
    public boolean isEvitarObstaculosCercanos() { return this.evitarObstaculosCercanos; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        TipoVehiculo otro = (TipoVehiculo) obj;
        return this.codigo == otro.codigo;
    }

    @Override
    public int hashCode() {
        return this.codigo;
    }

    @Override
    public String toString() {
        return this.codigo + ". " + this.nombre;
    }
}