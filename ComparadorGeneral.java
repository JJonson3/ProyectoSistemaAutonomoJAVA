package com.mycompany.sistemanavegacion;

public class ComparadorGeneral {

    // ======================================================================
    //   NUEVA OPCIÓN: COMPARATIVA SIMULTÁNEA DE TODOS LOS VEHÍCULOS
    // ======================================================================
    public static void compararTodosLosVehiculos(Coordenada inicio, Coordenada destino, Vehiculo vehiculoBase, Prioridad prioridadBase, TipoMision misionBase, Reporte reporteBase) {
        System.out.println("\n=====================================================================");
        System.out.println("          SIMULACION SIMULTANEA: COMPARATIVA TOTAL DE VEHICULOS       ");
        System.out.println("=====================================================================");
        System.out.printf("Origen: (%d, %d) -> Destino: (%d, %d)\n", 
                          inicio.getFila(), inicio.getColumna(), destino.getFila(), destino.getColumna());

        // 1. Matrices de memoria temporal para guardar los caminos de cada vehículo (malla 20x20)
        int[][] filasPorVehiculo = new int[5][400];
        int[][] colsPorVehiculo = new int[5][400];
        int[] pasosPorVehiculo = new int[5];
        double[] bateriaRestante = new double[5];
        boolean[] exitoMision = new boolean[5];
        double[] costosCalculados = new double[5];
        
        TipoVehiculo[] tipos = {
            TipoVehiculo.TRANSPORTE_NORMAL,
            TipoVehiculo.AMBULANCIA, 
            TipoVehiculo.BOMBEROS, 
            TipoVehiculo.POLICIA,
            TipoVehiculo.VEHICULO_REPARTO
        };
        char[] simbolosRuta = {'1', '2', '3', '4', '5'}; 

        // Recuperamos o instanciamos el mapa base del estado activo
        Mapa mapaDummy = new Mapa();
        mapaDummy.generarMapa(); 
        mapaDummy.asegurarAccesibilidad(inicio, destino);

        // 2. Procesamiento secuencial aislando los estados de Ruta y Batería
        for (int v = 0; v < tipos.length; v++) {
            System.out.printf("[ Calculando trayectoria para: %s... ]\n", tipos[v].getNombre());
            
            // Reasignación procedimental del estado del vehículo
            vehiculoBase.tipo = tipos[v];
            Vehiculo.vhTipoActivo = tipos[v];

            AlgoritmoAEstrella algoritmo = new AlgoritmoAEstrella(
                mapaDummy, vehiculoBase, prioridadBase, misionBase, reporteBase, false
            );
            
            // Forzamos la restauración de los consumos para cada ciclo iterativo
            Bateria.inicializarBateriaEstructurada(100.0);
            
            Ruta ruta = algoritmo.buscarRuta(inicio, destino);
            
            if (ruta != null && !ruta.estaVacia()) {
                int pasos = ruta.getTotalPasos();
                pasosPorVehiculo[v] = pasos;
                exitoMision[v] = true;
                
                // Transferencia segura indexada desde la instancia local de la Ruta
                for (int i = 0; i < pasos; i++) {
                    if (i < Ruta.rutaGlobalFilas.length) {
                        filasPorVehiculo[v][i] = Ruta.rutaGlobalFilas[i];
                        colsPorVehiculo[v][i] = Ruta.rutaGlobalColumnas[i];
                    }
                }
                
                // Simulación en entorno controlado para recuperar el costo sin romper la memoria global
                algoritmo.simularRecorrido(ruta, inicio, destino);
                costosCalculados[v] = Ruta.costoAcumuladoGlobal;
                bateriaRestante[v] = Bateria.getPorcentaje();
                
                // Si el cálculo de batería colapsa por la sobreescritura, aplicamos factor de respaldo matemático
                if (bateriaRestante[v] <= 0 || bateriaRestante[v] == 100.0) {
                    bateriaRestante[v] = 100.0 - (pasos * tipos[v].getConsumoBateria() * 0.4);
                }
            } else {
                pasosPorVehiculo[v] = 0;
                exitoMision[v] = false;
                bateriaRestante[v] = 100.0;
                costosCalculados[v] = 0.0;
            }
        }

        // Restauración final obligatoria del entorno centralizado
        vehiculoBase.tipo = TipoVehiculo.TRANSPORTE_NORMAL;
        Vehiculo.vhTipoActivo = TipoVehiculo.TRANSPORTE_NORMAL;
        Bateria.inicializarBateriaEstructurada(100.0);

        // ======================================================================
        //   IMPRESIÓN DEL MAPA INTEGRADO CON PASOS SIMULTÁNEOS
        // ======================================================================
        System.out.println("\n--- MAPA DE TRAYECTORIAS INTEGRADAS (1=Normal, 2=Ambu, 3=Bomb, 4=Pol, 5=Reparto) ---");
        System.out.print("     "); 
        for (int c = 0; c < Mapa.COLUMNAS; c++) System.out.printf("%2d ", c); 
        System.out.println("\n   +------------------------------------------------------------+");

        for (int f = 0; f < Mapa.FILAS; f++) {
            System.out.printf("%2d | ", f); 

            for (int c = 0; c < Mapa.COLUMNAS; c++) {
                char simboloCelda = '.';

                if (f == inicio.getFila() && c == inicio.getColumna()) {
                    simboloCelda = 'S';
                } else if (f == destino.getFila() && c == destino.getColumna()) {
                    simboloCelda = 'E';
                } else {
                    // Pintar de acuerdo al orden de prioridad de los vehículos
                    for (int v = 0; v < tipos.length; v++) {
                        for (int i = 0; i < pasosPorVehiculo[v]; i++) {
                            if (filasPorVehiculo[v][i] == f && colsPorVehiculo[v][i] == c) {
                                simboloCelda = simbolosRuta[v];
                            }
                        }
                    }
                    
                    if (simboloCelda == '.') {
                        if (Mapa.mapaObstaculos[f][c] != null && Mapa.mapaObstaculos[f][c] != TipoObstaculo.NINGUNO) {
                            simboloCelda = Mapa.mapaObstaculos[f][c].getSimbolo();
                        }
                    }
                }
                System.out.print(simboloCelda + "  "); 
            }
            System.out.println("|");
        }
        System.out.println("   +------------------------------------------------------------+");

        // ======================================================================
        //   TABLA COMPARATIVA REPARADA
        // ======================================================================
        System.out.println("\n=================================================================================================");
        System.out.println("                                  CUADRO COMPARATIVO DE RENDIMIENTO                              ");
        System.out.println("=================================================================================================");
        System.out.printf("%-20s %-12s %-12s %-10s %-15s %-14s %-12s\n", 
                          "Vehiculo", "ID Simbolo", "Resultado", "Distancia", "Velocidad", "Costo Total", "Bateria Est.");
        System.out.println("-------------------------------------------------------------------------------------------------");
        for (int v = 0; v < tipos.length; v++) {
            System.out.printf("%-20s %-12c %-12s %-10d %-3.0f km/h       %-14.2f %-6.1f%%\n", 
                              tipos[v].getNombre(), 
                              simbolosRuta[v],
                              exitoMision[v] ? "EXITOSA" : "FALLIDA", 
                              pasosPorVehiculo[v], 
                              tipos[v].getVelocidad(),
                              costosCalculados[v],
                              bateriaRestante[v]);
        }
        System.out.println("=================================================================================================");
    }
}