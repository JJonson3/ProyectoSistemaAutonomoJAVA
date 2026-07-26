package com.mycompany.sistemanavegacion;

public class Vehiculo {

    // ======================================================================
    //   VARIABLES GLOBALES ESTÁTICAS (Estado del Vehículo Activo en Memoria)
    // ======================================================================
    public static TipoVehiculo vhTipoActivo = TipoVehiculo.TRANSPORTE_NORMAL;

    // ======================================================================
    //   ATRIBUTOS LOCALES COMPATIBLES (Evitan el colapso de firmas externas)
    // ======================================================================
    public TipoVehiculo tipo;
    public Bateria bateria;

    // ======================================================================
    //   CONSTRUCTOR PUENTE (Intercepta la llamada y la vuelve estructurada)
    // ======================================================================
    public Vehiculo(TipoVehiculo tipo) {
        this.tipo = tipo;
        vhTipoActivo = tipo;
        
        // Inicializa el puente virtual de la batería
        this.bateria = new Bateria();
        Bateria.inicializarBateriaEstructurada(100.0);
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial PSeInt)
    // ======================================================================

    /**
     * Procesa de forma puramente matemática y lineal el costo de moverse a una celda.
     * Consolida los vectores globales de terrenos, misiones y prioridades.
     */
    public static double calcularCostoEstructurado(int fDes, int cDes, TipoVehiculo vh, TipoMision mi, Prioridad pr) {
        double costoBase = vh.getCostoPorMovimiento();
        
        // Extracción de datos desde las matrices estáticas globales del Mapa
        TipoTerreno terrenoDestino = Mapa.mapaTerrenos[fDes][cDes];
        TipoObstaculo obstaculoDestino = Mapa.mapaObstaculos[fDes][cDes];

        double costoTerreno = (terrenoDestino != null) ? terrenoDestino.getCostoMovimiento() : 1.0;
        double modificadorMision = mi.getMultiplicadorCosto();
        double modificadorPrioridad = pr.getPesoCosto();

        // Operación lineal combinada
        double costoMovimiento = costoBase * costoTerreno * modificadorMision * modificadorPrioridad;

        // Sumar penalización de obstáculos transitables
        if (obstaculoDestino != null && obstaculoDestino.isTransitable() && obstaculoDestino.getCostoAdicional() > 0) {
            costoMovimiento += obstaculoDestino.getCostoAdicional();
        }

        // Evaluar condiciones de seguridad perimetral
        double factorSeguridad = pr.getPesoSeguridad();
        if (vh.isEvitarObstaculosCercanos() || factorSeguridad > 1.0) {
            if (obstaculoDestino != null) {
                costoMovimiento += obstaculoDestino.getPenalizacionSeguridad() * factorSeguridad;
            }
        }

        return costoMovimiento;
    }

    /**
     * Calcula la tasa de descarga energética basándose en el tipo de terreno del mapa.
     */
    public static double calcularConsumoEstructurado(int fDes, int cDes, TipoVehiculo vh, Prioridad pr) {
        double consumoBase = vh.getConsumoBateria();
        TipoTerreno terrenoDestino = Mapa.mapaTerrenos[fDes][cDes];
        double consumoTerreno = (terrenoDestino != null) ? terrenoDestino.getConsumoBateria() : 1.0;
        double pesoBateria = pr.getPesoBateria();

        return consumoBase * consumoTerreno * pesoBateria;
    }

    // ======================================================================
    //   PUENTES DE REDIRECCIÓN DE SINTAXIS (Compatibilidad Directa)
    // ======================================================================

    public double calcularCostoMovimiento(Nodo destino, TipoMision mision, Prioridad prioridad) {
        return calcularCostoEstructurado(destino.getFila(), destino.getColumna(), this.tipo, mision, prioridad);
    }

    public double calcularConsumoBateria(Nodo destino, Prioridad prioridad) {
        return calcularConsumoEstructurado(destino.getFila(), destino.getColumna(), this.tipo, prioridad);
    }

    public TipoVehiculo getTipo() { return this.tipo; }
    public String getNombre() { return this.tipo.getNombre(); }
    public double getVelocidad() { return this.tipo.getVelocidad(); }
    public int getPrioridadTrafico() { return this.tipo.getPrioridad(); }
    public int getPesoHeuristica() { return this.tipo.getPesoHeuristica(); }
    public boolean isEvitarObstaculosCercanos() { return this.tipo.isEvitarObstaculosCercanos(); }
    public Bateria getBateria() { return this.bateria; }

    @Override
    public String toString() {
        return this.tipo.getNombre() + " | Velocidad: " + this.tipo.getVelocidad() + " km/h"
             + " | Prioridad: " + this.tipo.getPrioridad()
             + " | Bateria: " + String.format("%.1f%%", Bateria.cargaActual);
    }
}