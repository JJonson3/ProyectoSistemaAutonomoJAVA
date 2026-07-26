package com.mycompany.sistemanavegacion;

import java.util.ArrayList;
import java.util.List;

public class Reporte {

    // ======================================================================
    //   VARIABLES GLOBALES ESTÁTICAS (Estado Centralizado en Memoria)
    // ======================================================================
    public static TipoVehiculo repTipoVehiculo;
    public static TipoMision repTipoMision;
    public static Prioridad repPrioridad;

    public static int repDistanciaRecorrida;
    public static double repTiempoEstimado;
    public static double repTiempoTotal;
    public static int repNodosExplorados;
    public static int repNodosVisitados;

    public static int repObstaculosEncontrados;
    public static int repSemaforosEncontrados;
    public static int repPeatonesEncontrados;
    public static List<Evento> repEventosOcurridos = new ArrayList<>();

    public static double repBateriaInicial;
    public static double repBateriaFinal;
    public static double repConsumoBateria;
    public static int repRecargas;

    public static double repCostoTotal;
    public static int repDecisionesTomadas;
    public static int repRecalculaciones;
    public static String repResultadoMision = "Pendiente";

    // ======================================================================
    //   CONSTRUCTOR PUENTE (Evita colapsos de compatibilidad en el Menú)
    // ======================================================================
    public Reporte() {
        inicializarReporteGlobal();
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial PSeInt)
    // ======================================================================

    public static void inicializarReporteGlobal() {
        repEventosOcurridos.clear();
        repResultadoMision = "Pendiente";
        repDistanciaRecorrida = 0;
        repTiempoEstimado = 0.0;
        repTiempoTotal = 0.0;
        repNodosExplorados = 0;
        repNodosVisitados = 0;
        repObstaculosEncontrados = 0;
        repSemaforosEncontrados = 0;
        repPeatonesEncontrados = 0;
        repBateriaInicial = 100.0;
        repBateriaFinal = 100.0;
        repConsumoBateria = 0.0;
        repRecargas = 0;
        repCostoTotal = 0.0;
        repDecisionesTomadas = 0;
        repRecalculaciones = 0;
    }

    public static double calcularEficienciaEstructurada(int fIni, int cIni, int fDes, int cDes) {
        int distanciaDirecta = Coordenada.calcularDistanciaManhattan(fIni, cIni, fDes, cDes);
        if (repDistanciaRecorrida <= 0) return 0.0;
        return (double) distanciaDirecta / repDistanciaRecorrida * 100.0;
    }

    public static void calcularTiemposEstructurado(double velocidadVehiculo) {
        double distanciaKm = repDistanciaRecorrida * 0.1;
        repTiempoEstimado = (distanciaKm / velocidadVehiculo) * 60.0;

        double retrasoPorEventos = 0;
        for (Evento evento : repEventosOcurridos) {
            retrasoPorEventos += evento.getCostoAdicional() * 0.5;
        }
        repTiempoTotal = repTiempoEstimado + retrasoPorEventos;
    }

    // ======================================================================
    //   PUENTES DE REDIRECCIÓN DE SINTAXIS (Compatibilidad Directa)
    // ======================================================================

    public double calcularEficiencia(Coordenada inicio, Coordenada destino) {
        return calcularEficienciaEstructurada(inicio.getFila(), inicio.getColumna(), destino.getFila(), destino.getColumna());
    }

    public void calcularTiempos(double velocidadVehiculo) {
        calcularTiemposEstructurado(velocidadVehiculo);
    }

    public void mostrar(Coordenada inicio, Coordenada destino) {
        double eficiencia = calcularEficiencia(inicio, destino);

        System.out.println();
        System.out.println("======================================================================");
        System.out.println("                    REPORTE FINAL DE LA SIMULACION                    ");
        System.out.println("======================================================================");

        System.out.println("\n--- CONFIGURACION ---");
        System.out.println("  Tipo de vehiculo:      " + (repTipoVehiculo != null ? repTipoVehiculo.getNombre() : "N/A"));
        System.out.println("  Tipo de mision:        " + (repTipoMision != null ? repTipoMision.getNombre() : "N/A"));
        System.out.println("  Prioridad seleccionada:" + (repPrioridad != null ? " " + repPrioridad.getNombre() : " N/A"));

        System.out.println("\n--- RECORRIDO ---");
        System.out.println("  Coordenada de inicio:  " + inicio);
        System.out.println("  Coordenada de destino: " + destino);
        System.out.println("  Distancia recorrida:   " + repDistanciaRecorrida + " pasos");
        System.out.println("  Tiempo estimado:       " + String.format("%.2f", repTiempoEstimado) + " minutos");
        System.out.println("  Tiempo total:          " + String.format("%.2f", repTiempoTotal) + " minutos");

        System.out.println("\n--- ALGORITMO A* ---");
        System.out.println("  Nodos explorados:      " + repNodosExplorados);
        System.out.println("  Nodos visitados:       " + repNodosVisitados);
        System.out.println("  Decisiones tomadas:    " + repDecisionesTomadas);
        System.out.println("  Recalculaciones:       " + repRecalculaciones);

        System.out.println("\n--- OBSTACULOS Y EVENTOS ---");
        System.out.println("  Obstaculos encontrados: " + repObstaculosEncontrados);
        System.out.println("  Semaforos encontrados:  " + repSemaforosEncontrados);
        System.out.println("  Peatones encontrados:   " + repPeatonesEncontrados);
        System.out.println("  Eventos ocurridos:     " + repEventosOcurridos.size());
        if (!repEventosOcurridos.isEmpty()) {
            for (Evento evento : repEventosOcurridos) {
                System.out.println("    - " + evento.toString());
            }
        }

        System.out.println("\n--- BATERIA ---");
        System.out.println("  Bateria inicial:       " + String.format("%.1f%%", repBateriaInicial));
        System.out.println("  Bateria final:         " + String.format("%.1f%%", repBateriaFinal));
        System.out.println("  Consumo de bateria:    " + String.format("%.2f", repConsumoBateria) + " unidades");
        System.out.println("  Numero de recargas:    " + repRecargas);

        System.out.println("\n--- COSTOS ---");
        System.out.println("  Costo total:           " + String.format("%.2f", repCostoTotal));

        System.out.println("\n--- EFICIENCIA ---");
        System.out.println("  Distancia directa:     " + inicio.distanciaManhattan(destino) + " pasos (Manhattan)");
        System.out.println("  Distancia recorrida:   " + repDistanciaRecorrida + " pasos");
        System.out.println("  Eficiencia:            " + String.format("%.1f%%", eficiencia));

        System.out.println("\n--- RESULTADO ---");
        System.out.println("  Resultado de la mision: " + repResultadoMision);

        System.out.println();
        System.out.println("======================================================================");
        System.out.println("                      FIN DEL REPORTE                                 ");
        System.out.println("======================================================================");
    }

    // Setters y Getters enrutados de compatibilidad externa (Apagan advertencias)
    @SuppressWarnings("unused") public void setTipoVehiculo(TipoVehiculo t) { repTipoVehiculo = t; }
    @SuppressWarnings("unused") public void setTipoMision(TipoMision m) { repTipoMision = m; }
    @SuppressWarnings("unused") public void setPrioridad(Prioridad p) { repPrioridad = p; }
    @SuppressWarnings("unused") public void setDistanciaRecorrida(int d) { repDistanciaRecorrida = d; }
    @SuppressWarnings("unused") public void setNodosExplorados(int ne) { repNodosExplorados = ne; }
    @SuppressWarnings("unused") public void setNodosVisitados(int nv) { repNodosVisitados = nv; }
    @SuppressWarnings("unused") public void setObstaculosEncontrados(int oe) { repObstaculosEncontrados = oe; }
    @SuppressWarnings("unused") public void setSemaforosEncontrados(int se) { repSemaforosEncontrados = se; }
    @SuppressWarnings("unused") public void setPeatonesEncontrados(int pe) { repPeatonesEncontrados = pe; }
    @SuppressWarnings("unused") public void setEventosOcurridos(List<Evento> eo) { repEventosOcurridos = eo; }
    @SuppressWarnings("unused") public void setBateriaInicial(double bi) { repBateriaInicial = bi; }
    @SuppressWarnings("unused") public void setBateriaFinal(double bf) { repBateriaFinal = bf; }
    @SuppressWarnings("unused") public void setConsumoBateria(double cb) { repConsumoBateria = cb; }
    @SuppressWarnings("unused") public void setRecargas(int r) { repRecargas = r; }
    @SuppressWarnings("unused") public void setCostoTotal(double ct) { repCostoTotal = ct; }
    @SuppressWarnings("unused") public void setDecisionesTomadas(int dt) { repDecisionesTomadas = dt; }
    @SuppressWarnings("unused") public void setRecalculaciones(int rc) { repRecalculaciones = rc; }
    @SuppressWarnings("unused") public void setResultadoMision(String rm) { repResultadoMision = rm; }

    @SuppressWarnings("unused") public int getDistanciaRecorrida() { return repDistanciaRecorrida; }
    @SuppressWarnings("unused") public String getResultadoMision() { return repResultadoMision; }
}