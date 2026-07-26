package com.mycompany.sistemanavegacion;

public class Main {

    /**
     * Punto de entrada del programa (Estructurado).
     * Ejecuta los textos1 iniciales en la consola y enlaza directamente 
     * al 2procedimiento estático que controla el menú.
     *
     * @param args arg4umentos de línea de comando (no utilizados)
     */
    public static void
         main(String[] args) {
        System.out.println();
        System.out.println("======================================================================");
        System.out.println("        NAVEGACION AUTONOMA DE VEHICULOS INTELIGENTES");
        System.out.println("        Sistema de simulacion con algoritmo A* (A Estrella)");
        System.out.println("======================================================================");
        System.out.println("  Proyecto de Inteligencia Artificial — Grupo 1");
        System.out.println("  Mapa: 20x20 | Vehiculos: 5 | Misiones: 5 | Terrenos: 6");
        System.out.println("======================================================================");

        // PROCEDIMIENTO ESTRUCTURADO:
        // En lugar de crear un objeto (new MenuPrincipal()) llamamos a la función 
        // global y estática encargada de levantar la interfaz o secuencia de opciones.
        MenuPrincipal.ejecutarMenuEstructurado();
    }
}