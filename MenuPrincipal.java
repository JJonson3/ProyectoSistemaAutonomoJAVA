package com.mycompany.sistemanavegacion;

import java.util.Scanner;

public class MenuPrincipal {

    // ======================================================================
    //    VARIABLES GLOBALES ESTÁTICAS (Estado centralizado en memoria)
    // ======================================================================
    public static Scanner entradaDatos = new Scanner(System.in);
    public static TipoVehiculo vehiculoConfigurado = null;
    public static TipoMision misionConfigurada = null;
    
    // Historial global de pasos de los 5 tipos de vehículos
    public static int[] registroDistancias = {-1, -1, -1, -1, -1};

    // ======================================================================
    //    CONSTRUCTOR PUENTE (Evita colapsos de compatibilidad externa)
    // ======================================================================
    public MenuPrincipal() {
        // Estructura vacía para evitar errores si otra clase aún hace "new MenuPrincipal()"
    }

    public void ejecutar() {
        ejecutarMenuEstructurado();
    }

    // ======================================================================
    //    LÓGICA PROCEDIMENTAL PURA (Estilo Secuencial PSeInt)
    // ======================================================================
    
    /**
     * Punto de control secuencial del menú de la aplicación.
     * Reemplaza el bucle Repetir/Hasta Que de la interfaz original.
     */
    public static void ejecutarMenuEstructurado() {
        int opcionSeleccionada;

        do {
            imprimirOpcionesMenu();
            // CORRECCIÓN CLAVE: Se amplió el límite máximo de lectura de 6 a 7
            opcionSeleccionada = Utilidades.leerEntero(entradaDatos, "  Seleccione una opcion: ", 1, 7);

            switch (opcionSeleccionada) {
                case 1:
                    procesarArranqueSimulacion();
                    break;
                case 2:
                    seleccionarVehiculoSistema();
                    break;
                case 3:
                    seleccionarMisionSistema();
                    break;
                case 4:
                    // NUEVO SUBPROCESO DE COMPARACIÓN SIMULTÁNEA DE VEHÍCULOS
                    procesarComparacionSimultanea();
                    break;
                case 5:
                    desplegarHistorialDistancias();
                    break;
                case 6:
                    desplegarAyudaSimbolos();
                    break;
                case 7:
                    System.out.println("\n  Saliendo del programa...");
                    System.out.println("  Gracias por usar el Sistema de Navegacion Autonoma.");
                    break;
                default:
                    System.out.println("  Opcion invalida, intente de nuevo.");
            }
        } while (opcionSeleccionada != 7);

        entradaDatos.close();
    }

    private static void imprimirOpcionesMenu() {
        System.out.println();
        Utilidades.separador();
        System.out.println("    NAVEGACION AUTONOMA DE VEHICULOS INTELIGENTES");
        Utilidades.separador();
        System.out.println("  1. Iniciar simulacion");
        System.out.println("  2. Configurar tipo de vehiculo");
        System.out.println("  3. Configurar tipo de mision");
        System.out.println("  4. Comparar todos los vehiculos"); // <-- Nueva opción añadida
        System.out.println("  5. Ver distancias recorridas por vehiculos");
        System.out.println("  6. Ayuda (leyenda de simbolos)");
        System.out.println("  7. Salir");
        Utilidades.separadorMenor();

        if (vehiculoConfigurado != null) {
            System.out.println("  Vehiculo actual: " + vehiculoConfigurado.getNombre());
        } else {
            System.out.println("  Vehiculo actual: Sin configurar");
        }
        
        if (misionConfigurada != null) {
            System.out.println("  Mision actual:   " + misionConfigurada.getNombre());
        } else {
            System.out.println("  Mision actual:   Sin configurar");
        }
        Utilidades.separadorMenor();
    }

    private static void seleccionarVehiculoSistema() {
        System.out.println("\n--- TIPO DE VEHICULO ---");
        for (TipoVehiculo tipo : TipoVehiculo.values()) {
            System.out.println("  " + tipo.toString());
            System.out.println("     Velocidad: " + tipo.getVelocidad() + " km/h"
                + " | Consumo: " + tipo.getConsumoBateria()
                + " | Prioridad: " + tipo.getPrioridad()
                + " | Costo/mov: " + tipo.getCostoPorMovimiento());
        }
        Utilidades.separadorMenor();

        int codigo = Utilidades.leerEntero(entradaDatos, "  Seleccione el tipo de vehiculo: ", 1, 5);
        vehiculoConfigurado = TipoVehiculo.desdeCodigo(codigo);

        System.out.println("\n  Vehiculo configurado: " + vehiculoConfigurado.getNombre());
    }

    private static void seleccionarMisionSistema() {
        System.out.println("\n--- TIPO DE MISION ---");
        for (TipoMision tipo : TipoMision.values()) {
            System.out.println("  " + tipo.toString());
            System.out.println("     Mod. heuristica: " + tipo.getMultiplicadorHeuristica()
                + " | Mod. costo: " + tipo.getMultiplicadorCosto()
                + " | Tolerancia riesgo: " + tipo.getToleranciaRiesgo());
        }
        Utilidades.separadorMenor();

        int codigo = Utilidades.leerEntero(entradaDatos, "  Seleccione el tipo de mision: ", 1, 5);
        misionConfigurada = TipoMision.desdeCodigo(codigo);

        System.out.println("\n  Mision configurada: " + misionConfigurada.getNombre());
    }

    private static Prioridad capturarPrioridadRuta() {
        System.out.println("\n--- ¿QUE DESEA PRIORIZAR? ---");
        for (Prioridad p : Prioridad.values()) {
            System.out.println("  " + p.toString());
        }
        Utilidades.separadorMenor();

        int codigo = Utilidades.leerEntero(entradaDatos, "  Seleccione la prioridad: ", 1, 5);
        Prioridad prioridad = Prioridad.desdeCodigo(codigo);

        System.out.println("  Prioridad seleccionada: " + prioridad.getNombre());
        return prioridad;
    }

    private static void procesarArranqueSimulacion() {
        if (vehiculoConfigurado == null) {
            System.out.println("\n  Debe configurar primero el tipo de vehiculo (opcion 2).");
            return;
        }
        if (misionConfigurada == null) {
            System.out.println("\n  Debe configurar primero el tipo de mision (opcion 3).");
            return;
        }

        Prioridad prioridad = capturarPrioridadRuta();

        System.out.println();
        int modoVerbosoOpcion = Utilidades.leerEntero(entradaDatos,
            "  ¿Desea ver la explicacion paso a paso del algoritmo? (1=Si, 2=No): ", 1, 2);
        boolean modoVerboso = (modoVerbosoOpcion == 1);

        Vehiculo vehiculo = new Vehiculo(vehiculoConfigurado);
        Reporte reporte = new Reporte();
        
        // Inicialización obligatoria de la memoria estática de Reporte
        Reporte.inicializarReporteGlobal();
        Reporte.repTipoVehiculo = vehiculoConfigurado;
        Reporte.repTipoMision = misionConfigurada;
        Reporte.repPrioridad = prioridad;
        Reporte.repBateriaInicial = Bateria.getPorcentaje(); 

        System.out.println();
        Utilidades.separador();
        System.out.println("    NAVEGACION AUTONOMA DE VEHICULOS INTELIGENTES");
        Utilidades.separador();
        System.out.println("  Vehiculo: " + vehiculo.getNombre() + " | Mision: " + misionConfigurada.getNombre());
        System.out.println("  Prioridad: " + prioridad.getNombre());
        System.out.println("  Mapa de " + Mapa.FILAS + " x " + Mapa.COLUMNAS);

        System.out.println("\n  Generando mapa...");
        Mapa mapa = new Mapa();
        mapa.generarMapa();
        System.out.println("  Mapa generado con exito.");

        Coordenada inicio = Utilidades.leerCoordenada(entradaDatos, "--- COORDENADA DE INICIO ---", Mapa.FILAS, Mapa.COLUMNAS);
        Coordenada destino;
        
        do {
            destino = Utilidades.leerCoordenada(entradaDatos, "--- COORDENADA DE DESTINO ---", Mapa.FILAS, Mapa.COLUMNAS);
            if (destino.equals(inicio)) {
                System.out.println("  El destino no puede ser igual al inicio.");
            }
        } while (destino.equals(inicio));

        mapa.asegurarAccesibilidad(inicio, destino);
        mapa.mostrar(inicio, destino, null, "Mapa generado (S=inicio, E=destino, #=obstaculo, .=libre):");
        mapa.mostrarLeyenda();

        AlgoritmoAEstrella algoritmo = new AlgoritmoAEstrella(mapa, vehiculo, prioridad, misionConfigurada, reporte, modoVerboso);
        algoritmo.mostrarVectorSimple(inicio, destino);

        System.out.println("\n  Ejecutando algoritmo A*...");
        Ruta ruta = algoritmo.buscarRuta(inicio, destino);

        if (ruta.estaVacia()) {
            System.out.println("\n  RESULTADO: No existe una ruta posible. El destino esta bloqueado.");
            Reporte.repResultadoMision = "FALLIDA - No existe ruta posible";
            Reporte.repDistanciaRecorrida = 0;
            Reporte.repBateriaFinal = Bateria.getPorcentaje();
            Reporte.repConsumoBateria = Bateria.consumoTotal;
            Reporte.repCostoTotal = 0;
            Reporte.repRecargas = 0;
            reporte.mostrar(inicio, destino);
            return;
        }

        System.out.println("\n  RUTA OPTIMA ENCONTRADA (" + ruta.getTotalPasos() + " pasos):");
        mapa.mostrar(inicio, destino, ruta, "Mapa con la ruta marcada (* = ruta):");

        // Ejecutar simulación paso a paso del recorrido
        Ruta rutaRecorrida = algoritmo.simularRecorrido(ruta, inicio, destino);
        mapa.mostrar(inicio, destino, rutaRecorrida, "Mapa final con la ruta recorrida:");

        // ======================================================================
        //    SINCRONIZACIÓN PROCEDIMENTAL DE MÉTRICAS HACIA EL REPORTE
        // ======================================================================
        Reporte.repDistanciaRecorrida = Ruta.cantidadPasosGlobal;
        Reporte.repNodosExplorados = AlgoritmoAEstrella.nodosExplorados;
        Reporte.repNodosVisitados = Ruta.cantidadPasosGlobal;
        
        Reporte.repDecisionesTomadas = AlgoritmoAEstrella.decisionesTomadas;
        Reporte.repBateriaFinal = Bateria.getPorcentaje();
        Reporte.repConsumoBateria = Bateria.consumoTotal;
        Reporte.repRecargas = Bateria.recargas;
        Reporte.repCostoTotal = Ruta.costoAcumuladoGlobal;
        Reporte.calcularTiemposEstructurado(vehiculo.getVelocidad());

        if (Ruta.cantidadPasosGlobal > 0) {
            int ultimaFila = Ruta.rutaGlobalFilas[Ruta.cantidadPasosGlobal - 1];
            int ultimaColumna = Ruta.rutaGlobalColumnas[Ruta.cantidadPasosGlobal - 1];

            if (ultimaFila == destino.getFila() && ultimaColumna == destino.getColumna()) {
                Reporte.repResultadoMision = "EXITOSA - Destino alcanzado";
            } else {
                Reporte.repResultadoMision = "PARCIAL - No se alcanzo el destino final";
            }
        } else {
            Reporte.repResultadoMision = "FALLIDA - No se pudo iniciar el recorrido";
        }

        reporte.mostrar(inicio, destino);
        registroDistancias[vehiculoConfigurado.getCodigo() - 1] = Reporte.repDistanciaRecorrida;
    }

    private static void procesarComparacionSimultanea() {
        TipoVehiculo vehiculoTemporal = (vehiculoConfigurado != null) ? vehiculoConfigurado : TipoVehiculo.TRANSPORTE_NORMAL;
        TipoMision misionTemporal = (misionConfigurada != null) ? misionConfigurada : TipoMision.desdeCodigo(1);
        
        System.out.println("\n--- COORDENADAS PARA LA COMPARATIVA GLOBAL ---");
        Coordenada inicio = Utilidades.leerCoordenada(entradaDatos, "--- COORDENADA DE INICIO ---", Mapa.FILAS, Mapa.COLUMNAS);
        Coordenada destino;
        
        do {
            destino = Utilidades.leerCoordenada(entradaDatos, "--- COORDENADA DE DESTINO ---", Mapa.FILAS, Mapa.COLUMNAS);
            if (destino.equals(inicio)) {
                System.out.println("  El destino no puede ser igual al inicio.");
            }
        } while (destino.equals(inicio));

        Vehiculo vehiculoBase = new Vehiculo(vehiculoTemporal);
        Prioridad prioridadBase = Prioridad.desdeCodigo(1); 
        Reporte reporteBase = new Reporte();

        ComparadorGeneral.compararTodosLosVehiculos(inicio, destino, vehiculoBase, prioridadBase, misionTemporal, reporteBase);
    }

    private static void desplegarHistorialDistancias() {
        System.out.println("\n--- DISTANCIAS RECORRIDAS ---");
        for (TipoVehiculo tipo : TipoVehiculo.values()) {
            int distancia = registroDistancias[tipo.getCodigo() - 1];
            if (distancia == -1) {
                System.out.println("  " + tipo.getNombre() + ": Sin datos todavia.");
            } else {
                System.out.println("  " + tipo.getNombre() + ": " + distancia + " pasos recorridos.");
            }
        }
    }

    private static void desplegarAyudaSimbolos() {
        System.out.println("\n--- AYUDA: LEYENDA DE SIMBOLOS DEL MAPA ---\n");
        System.out.println("  MARCADORES DE RUTA:");
        System.out.println("    S = Punto de inicio\n    E = Punto de destino\n    * = Ruta encontrada por el algoritmo A*\n");
        System.out.println("  OBSTACULOS INTRANSITABLES:");
        System.out.println("    # = Calle cerrada (no se puede pasar)\n    O = Obra en construccion (no se puede pasar)\n");
        System.out.println("  OBSTACULOS TRANSITABLES (con costo):");
        System.out.println("    F = Semaforo (costo +2.0)\n    T = Trafico (costo +3.0)\n    P = Peaton (costo +1.5)\n    X = Accidente (costo +4.0)\n");
        System.out.println("  PUNTOS DE INTERES:");
        System.out.println("    H = Hospital\n    K = Estacion de policia\n    B = Estacion de bomberos\n    C = Estacion de carga (recarga bateria)\n");
        System.out.println("  TIPOS DE TERRENO:");
        System.out.println("    . = Calle normal (costo 1.0)\n    A = Avenida (costo 0.8)\n    Z = Zona escolar (costo 1.8)");
        System.out.println("    D = Terreno dificil (costo 2.5)\n    R = Calle rápida (costo 0.5)\n    L = Calle lenta (costo 1.5)");
    }
}