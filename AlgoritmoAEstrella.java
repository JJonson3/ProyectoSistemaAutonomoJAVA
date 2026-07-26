package com.mycompany.sistemanavegacion;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AlgoritmoAEstrella {

    // Variables globales locales para el procedimiento de búsqueda
    public static int nodosExplorados = 0;
    public static int decisionesTomadas = 0;
    @SuppressWarnings("unused")
    private static final Random random = new Random();
    
    // Atributos de control para la ejecución estructurada
    private final Vehiculo vehiculoActivo;
    private final Prioridad prioridadActiva;
    private final TipoMision misionActiva;

    // ======================================================================
    //   CONSTRUCTOR PUENTE ADAPTADO A LA CONFIGURACIÓN ACTIVA
    // ======================================================================
    public AlgoritmoAEstrella(Mapa mapa, Vehiculo vehiculo, Prioridad prioridad,
                              TipoMision mision, Reporte reporte, boolean modoVerboso) {
        this.vehiculoActivo = vehiculo;
        this.prioridadActiva = prioridad;
        this.misionActiva = mision;
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES (Estilo PSeInt / C)
    // ======================================================================

    public Ruta buscarRuta(Coordenada inicio, Coordenada destino) {
        // Forzar limpieza manual estructurada de la ruta antes de calcular
        Ruta.reiniciarRutaEstructurada();
        
        // Reiniciar contadores estructurados
        nodosExplorados = 0;
        decisionesTomadas = 0;

        // Estructuras locales de control para la malla de 20x20
        boolean[][] listaAbierta = new boolean[20][20];
        boolean[][] listaCerrada = new boolean[20][20];
        double[][] costoG = new double[20][20];
        double[][] costoF = new double[20][20];
        int[][] padreFila = new int[20][20];
        int[][] padreColumna = new int[20][20];

        // Inicialización de matrices de costo
        for (int f = 0; f < 20; f++) {
            for (int c = 0; c < 20; c++) {
                costoG[f][c] = 999999.0;
                costoF[f][c] = 999999.0;
            }
        }

        // Configurar punto inicial
        int fIni = inicio.getFila();
        int cIni = inicio.getColumna();
        costoG[fIni][cIni] = 0.0;
        costoF[fIni][cIni] = Coordenada.calcularDistanciaManhattan(fIni, cIni, destino.getFila(), destino.getColumna());
        listaAbierta[fIni][cIni] = true;

        while (true) {
            int fAct = -1;
            int cAct = -1;
            double menorF = 999999.0;

            // Búsqueda lineal secuencial del mejor nodo (Sin PriorityQueue)
            for (int f = 0; f < 20; f++) {
                for (int c = 0; c < 20; c++) {
                    if (listaAbierta[f][c] && costoF[f][c] < menorF) {
                        menorF = costoF[f][c];
                        fAct = f;
                        cAct = c;
                    }
                }
            }

            // CONTROL DE SEGURIDAD: Si no hay más nodos por evaluar y no llegamos al destino
            if (fAct == -1 || cAct == -1) {
                Ruta.reiniciarRutaEstructurada();
                return new Ruta(); 
            }

            listaAbierta[fAct][cAct] = false;
            listaCerrada[fAct][cAct] = true;
            nodosExplorados++;
            decisionesTomadas++;

            // Condición de parada: Llegamos al destino de forma exitosa
            if (fAct == destino.getFila() && cAct == destino.getColumna()) {
                return reconstruirRutaEstructurada(fAct, cAct, fIni, cIni, padreFila, padreColumna);
            }

            // Expandir en las 4 direcciones cardinales
            int[] despF = {-1, 1, 0, 0};
            int[] despC = {0, 0, -1, 1};

            for (int i = 0; i < 4; i++) {
                int fVecino = fAct + despF[i];
                int cVecino = cAct + despC[i];

                if (fVecino >= 0 && fVecino < 20 && cVecino >= 0 && cVecino < 20) {
                    if (listaCerrada[fVecino][cVecino] || 
                        Mapa.mapaObstaculos[fVecino][cVecino] == TipoObstaculo.CALLE_CERRADA || 
                        Mapa.mapaObstaculos[fVecino][cVecino] == TipoObstaculo.OBRA_CONSTRUCCION) {
                        continue;
                    }

                    // LLAMADA AL MOTOR DE COSTO ESTRUCTURADO
                    double costoMovimiento = Vehiculo.calcularCostoEstructurado(
                        fVecino, cVecino, vehiculoActivo.getTipo(), misionActiva, prioridadActiva
                    );
                    
                    double nuevoG = costoG[fAct][cAct] + costoMovimiento;

                    if (nuevoG < costoG[fVecino][cVecino]) {
                        padreFila[fVecino][cVecino] = fAct;
                        padreColumna[fVecino][cVecino] = cAct;
                        costoG[fVecino][cVecino] = nuevoG;
                        
                        double h = Coordenada.calcularDistanciaManhattan(fVecino, cVecino, destino.getFila(), destino.getColumna());
                        costoF[fVecino][cVecino] = nuevoG + (h * (1.0 + vehiculoActivo.getPesoHeuristica()));
                        
                        listaAbierta[fVecino][cVecino] = true;
                    }
                }
            }
        }
    }

    private Ruta reconstruirRutaEstructurada(int fAct, int cAct, int fIni, int cIni, int[][] padreFila, int[][] padreColumna) {
        // SEGURIDAD EXTENDIDA: Si las coordenadas del padre apuntan a 0 y no es el inicio, la ruta es inválida
        if (padreFila[fAct][cAct] == 0 && padreColumna[fAct][cAct] == 0 && !(fAct == fIni && cAct == cIni)) {
            Ruta.reiniciarRutaEstructurada();
            return new Ruta();
        }

        Ruta rutaFinal = new Ruta();
        List<Nodo> nodosCamino = new ArrayList<>();

        // 1. Limpiar por completo el registro estático de la ruta antes de llenarlo
        Ruta.reiniciarRutaEstructurada();

        // 2. Reconstruir el camino desde el destino hacia atrás
        while (!(fAct == fIni && cAct == cIni)) {
            Coordenada coord = new Coordenada(fAct, cAct);
            Nodo n = new Nodo(coord);
            
            n.setTerreno(Mapa.mapaTerrenos[fAct][cAct]);
            n.setObstaculo(Mapa.mapaObstaculos[fAct][cAct]);
            
            nodosCamino.add(0, n); 

            int copiaF = fAct;
            fAct = padreFila[copiaF][cAct];
            cAct = padreColumna[copiaF][cAct];
        }
        
        Nodo nodoInicio = new Nodo(new Coordenada(fIni, cIni));
        nodoInicio.setTerreno(Mapa.mapaTerrenos[fIni][cIni]);
        nodoInicio.setObstaculo(Mapa.mapaObstaculos[fIni][cIni]);
        nodosCamino.add(0, nodoInicio);
        
        // 3. ACTUALIZACIÓN OBLIGATORIA DEL VECTOR GLOBAL PARA EL REPORTE
        for (Nodo nodo : nodosCamino) {
            Ruta.registrarPasoEstructurado(nodo.getFila(), nodo.getColumna());
        }
        
        rutaFinal.setNodos(nodosCamino);
        return rutaFinal;
    }

    public Ruta simularRecorrido(Ruta rutaOriginal, Coordenada inicio, Coordenada destino) {
        if (rutaOriginal == null || rutaOriginal.estaVacia()) return rutaOriginal;

        System.out.println("\n=== SIMULACION PROCEDIMENTAL DEL RECORRIDO ===");
        
        int pasosTotales = rutaOriginal.getTotalPasos();
        Ruta rutaRecorridas = new Ruta(true); 
        double costoAcumulado = 0.0;
        
        for (int i = 0; i < pasosTotales; i++) {
            Nodo nodoActual = rutaOriginal.obtenerNodo(i);
            if (nodoActual == null) continue;
            
            rutaRecorridas.agregar(nodoActual);
            
            int f = nodoActual.getFila();
            int c = nodoActual.getColumna();

            System.out.print("  [Paso " + (i + 1) + "] Vehiculo en posicion: (" + f + ", " + c + ")");
            if (nodoActual.getTerreno() != null) {
                System.out.print(" [" + nodoActual.getTerreno().getNombre() + "]");
            }
            System.out.println();

            // ======================================================================
            //   DETECCIÓN Y CONTEO DE OBSTÁCULOS EN LA SIMULACIÓN
            // ======================================================================
            TipoObstaculo obstaculoEnCelda = Mapa.mapaObstaculos[f][c];
            if (obstaculoEnCelda != null && obstaculoEnCelda != TipoObstaculo.NINGUNO) {
                Reporte.repObstaculosEncontrados++;
                
                if (obstaculoEnCelda == TipoObstaculo.SEMAFORO) {
                    Reporte.repSemaforosEncontrados++;
                } else if (obstaculoEnCelda == TipoObstaculo.PEATON) {
                    Reporte.repPeatonesEncontrados++;
                }
            }

            // Consumo de batería dinámico estructurado basado en la superficie del mapa
            if (i > 0) {
                double consumoPaso = Vehiculo.calcularConsumoEstructurado(f, c, vehiculoActivo.getTipo(), prioridadActiva);
                Bateria.consumir(consumoPaso); 
                
                double costoPaso = Vehiculo.calcularCostoEstructurado(f, c, vehiculoActivo.getTipo(), misionActiva, prioridadActiva);
                costoAcumulado += costoPaso;
            }

            // Detección estructurada de batería baja
            if (Bateria.esBaja() && i < pasosTotales - 1) {
                System.out.println("  -> ¡Alerta de bateria baja! Buscando una parada técnica en Estación de Carga...");
                Bateria.recargar();
            }
        }
        
        // ASIGNACIÓN OBLIGATORIA A LA MEMORIA CENTRAL DE RUTA
        Ruta.costoAcumuladoGlobal = costoAcumulado;
        return rutaRecorridas;
    }

    public void mostrarVectorSimple(Coordenada inicio, Coordenada destino) {
        int despFila = destino.getFila() - inicio.getFila();
        int despColumna = destino.getColumna() - inicio.getColumna();
        int manhattan = Coordenada.calcularDistanciaManhattan(inicio.getFila(), inicio.getColumna(), destino.getFila(), destino.getColumna());

        System.out.println("\n--- VECTOR INICIO -> DESTINO ---");
        System.out.printf("  Desplazamiento: %d filas y %d columnas.\n", despFila, despColumna);
        System.out.printf("  Distancia Manhattan base: %d pasos.\n", manhattan);
    }
}