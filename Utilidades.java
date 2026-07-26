package com.mycompany.sistemanavegacion;

import java.util.Scanner;

public class Utilidades {

    // ======================================================================
    //   MATRICES GLOBALES ESTÁTICAS DE INTERCAMBIO (Estilo PSeInt / C)
    // ======================================================================
    // En lugar de retornar un objeto Coordenada, las funciones guardan la 
    // última fila y columna capturada en estas variables globales de paso.
    public static int coordenadaFilaCapturada = 0;
    public static int coordenadaColumnaCapturada = 0;

    // ======================================================================
    //   LÓGICA PROCEDIMENTAL PURA (Estilo Secuencial Validado)
    // ======================================================================

    /**
     * Solicita al usuario un número entero dentro de un rango válido.
     * Reemplaza el bucle Repetir/Hasta Que de PSeInt aislando la lógica de datos.
     */
    public static int leerEntero(Scanner scanner, String mensaje, int minimo, int maximo) {
        int valor;
        while (true) {
            System.out.print(mensaje);
            try {
                String entrada = scanner.nextLine().trim();
                valor = Integer.parseInt(entrada);
                if (valor >= minimo && valor <= maximo) {
                    return valor;
                } else {
                    System.out.println("  Error: El valor debe estar entre " + minimo + " y " + maximo + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("  Error: Debe ingresar un numero entero valido.");
            }
        }
    }

    /**
     * Procedimiento estático puro que lee fila y columna de forma independiente.
     * Almacena los resultados en las variables estáticas globales sin crear objetos.
     */
    @SuppressWarnings("unused")
    public static void capturarCoordenadaEstructurada(Scanner scanner, String titulo, int filas, int columnas) {
        System.out.println();
        System.out.println(titulo);

        coordenadaFilaCapturada = leerEntero(scanner, "  Fila (0 a " + (filas - 1) + "): ", 0, filas - 1);
        coordenadaColumnaCapturada = leerEntero(scanner, "  Columna (0 a " + (columnas - 1) + "): ", 0, columnas - 1);
    }

    // ======================================================================
    //   PUENTE DE COMPATIBILIDAD EXTERNA (Evita Errores de Compilación)
    // ======================================================================
    
    /**
     * Mantiene la firma exacta solicitada por MenuPrincipal.java.
     * Transfiere internamente la captura al procedimiento estructurado y empaqueta 
     * el tipo compatible para que el compilador no genere fallos.
     */
    public static Coordenada leerCoordenada(Scanner scanner, String titulo, int filas, int columnas) {
        capturarCoordenadaEstructurada(scanner, titulo, filas, columnas);
        return new Coordenada(coordenadaFilaCapturada, coordenadaColumnaCapturada);
    }

    // ======================================================================
    //   SEPARADORES VISUALES
    // ======================================================================

    public static void separador() {
        System.out.println("============================================================");
    }

    public static void separadorMenor() {
        System.out.println("------------------------------------------------------------");
    }

    @SuppressWarnings("unused")
    public static void lineaEnBlanco() {
        System.out.println();
    }
}