package com.mycompany.sistemanavegacion;

public class Evento {

    // ======================================================================
    //   VARIABLES GLOBALES ESTÁTICAS (Datos del evento en el último paso)
    // ======================================================================
    public static TipoEvento evtTipo;
    public static Coordenada evtPosicion;
    public static String evtDescripcion;
    public static int evtTurno;

    // ======================================================================
    //   ATRIBUTOS COMPATIBLES (Evitan el colapso de colecciones y reportes externos)
    // ======================================================================
    public TipoEvento tipo;
    public Coordenada posicion;
    public String descripcion;
    public int turno;

    // ======================================================================
    //   CONSTRUCTOR INTERRUPTOR (Recibe la llamada POO y la vuelve estructurada)
    // ======================================================================
    public Evento(TipoEvento tipo, Coordenada posicion, int turno) {
        registrarEventoGlobal(tipo, posicion, turno);
        
        // Asignación local sólo para no romper el almacenamiento en las listas del Reporte
        this.tipo = tipo;
        this.posicion = posicion;
        this.descripcion = (tipo != null) ? tipo.getDescripcion() : "Ninguno";
        this.turno = turno;
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo PSeInt / C)
    // ======================================================================

    /**
     * Guarda la información del evento activo directamente en la memoria global.
     */
    public static void registrarEventoGlobal(TipoEvento tipo, Coordenada posicion, int turno) {
        evtTipo = tipo;
        evtPosicion = posicion;
        evtDescripcion = (tipo != null) ? tipo.getDescripcion() : "Ninguno";
        evtTurno = turno;
    }

    /**
     * Aplica el bloqueo sobre las matrices del mapa usando datos primitivos y globales.
     * Modifica el obstáculo a calle cerrada si la configuración del evento lo exige.
     */
    public static void aplicarEfectoMapaEstructurado(TipoEvento tipo, Coordenada posicion, Mapa mapa) {
        if (tipo != null && tipo.isBloquea() && posicion != null) {
            int f = posicion.getFila();
            int c = posicion.getColumna();
            // Validación física de límites sobre la memoria global estática del mapa
            if (f >= 0 && f < Mapa.FILAS && c >= 0 && c < Mapa.COLUMNAS) {
                Mapa.mapaObstaculos[f][c] = TipoObstaculo.CALLE_CERRADA;
            }
        }
    }

    /**
     * Evalúa de forma directa si un tipo de evento exige un nuevo cálculo de ruta.
     */
    public static boolean comprobarNecesidadRecalculo(TipoEvento tipo) {
        if (tipo == null) return false;
        return tipo.isRequiereRecalculo();
    }

    /**
     * Obtiene el costo matemático adicional asociado al evento del parámetro.
     */
    public static double obtenerPenalizacionCosto(TipoEvento tipo) {
        if (tipo == null) return 0.0;
        return tipo.getCostoAdicional();
    }

    // ======================================================================
    //   PUENTES DE COMPATIBILIDAD CON REQUERIMIENTOS EXISTENTES
    // ======================================================================

    public void aplicar(Mapa mapa) {
        aplicarEfectoMapaEstructurado(this.tipo, this.posicion, mapa);
    }

    public boolean requiereRecalculo() {
        return comprobarNecesidadRecalculo(this.tipo);
    }

    public double getCostoAdicional() {
        return obtenerPenalizacionCosto(this.tipo);
    }

    public TipoEvento getTipo() { return this.tipo; }
    public Coordenada getPosicion() { return this.posicion; }
    public String getDescripcion() { return this.descripcion; }
    public int getTurno() { return this.turno; }

    @Override
    public String toString() {
        return "[Turno " + turno + "] " + descripcion + " en " + posicion;
    }
}