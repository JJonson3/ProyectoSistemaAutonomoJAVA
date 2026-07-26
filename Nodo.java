package com.mycompany.sistemanavegacion;

public class Nodo implements Comparable<Nodo> {

    // ======================================================================
    //   MATRICES GLOBALES ESTÁTICAS (Datos del algoritmo para las celdas 20x20)
    // ======================================================================
    public static double[][] matrizG = new double[20][20];
    public static double[][] matrizH = new double[20][20];
    public static int[][] matrizPadreFila = new int[20][20];
    public static int[][] matrizPadreColumna = new int[20][20];
    public static boolean[][] matrizVisitados = new boolean[20][20];

    // ======================================================================
    //   ATRIBUTOS LOCALES COMPATIBLES (Evitan el colapso del motor del A*)
    // ======================================================================
    public Coordenada posicion;
    public TipoTerreno terreno;
    public TipoObstaculo obstaculo;

    // ======================================================================
    //   CONSTRUCTOR PUENTE (Intercepta llamadas POO y sincroniza con matrices)
    // ======================================================================
    public Nodo(Coordenada posicion) {
        this.posicion = posicion;
        this.terreno = TipoTerreno.CALLE_NORMAL;
        this.obstaculo = TipoObstaculo.NINGUNO;
        
        int f = posicion.getFila();
        int c = posicion.getColumna();
        
        // Inicialización del estado de esta celda específica en las matrices
        matrizG[f][c] = Double.MAX_VALUE;
        matrizH[f][c] = 0.0;
        matrizPadreFila[f][c] = -1;
        matrizPadreColumna[f][c] = -1;
        matrizVisitados[f][c] = false;
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial PSeInt)
    // ======================================================================

    public static double calcularCostoF(int f, int c) {
        return matrizG[f][c] + matrizH[f][c];
    }

    public static void reiniciarBloqueBusqueda() {
        for (int f = 0; f < 20; f++) {
            for (int c = 0; c < 20; c++) {
                matrizG[f][c] = Double.MAX_VALUE;
                matrizH[f][c] = 0.0;
                matrizPadreFila[f][c] = -1;
                matrizPadreColumna[f][c] = -1;
                matrizVisitados[f][c] = false;
            }
        }
    }

    // ======================================================================
    //   PUENTES DE REDIRECCIÓN DE SINTAXIS (Compatibilidad Directa)
    // ======================================================================

    public double getF() {
        return calcularCostoF(posicion.getFila(), posicion.getColumna());
    }

    public boolean esTransitable() {
        return this.obstaculo.isTransitable();
    }

    public boolean esEstacionCarga() {
        return this.obstaculo == TipoObstaculo.ESTACION_CARGA;
    }

    public void resetearParaBusqueda() {
        int f = posicion.getFila();
        int c = posicion.getColumna();
        matrizG[f][c] = Double.MAX_VALUE;
        matrizH[f][c] = 0.0;
        matrizPadreFila[f][c] = -1;
        matrizPadreColumna[f][c] = -1;
        matrizVisitados[f][c] = false;
    }

    // Getters y Setters enrutados directamente a las matrices globales estáticas
    public Coordenada getPosicion() { return this.posicion; }
    public int getFila() { return this.posicion.getFila(); }
    public int getColumna() { return this.posicion.getColumna(); }
    
    public double getG() { return matrizG[posicion.getFila()][posicion.getColumna()]; }
    public void setG(double g) { matrizG[posicion.getFila()][posicion.getColumna()] = g; }

    public double getH() { return matrizH[posicion.getFila()][posicion.getColumna()]; }
    public void setH(double h) { matrizH[posicion.getFila()][posicion.getColumna()] = h; }

    public boolean isVisitado() { return matrizVisitados[posicion.getFila()][posicion.getColumna()]; }
    public void setVisitado(boolean visitado) { matrizVisitados[posicion.getFila()][posicion.getColumna()] = visitado; }

    public TipoTerreno getTerreno() { return this.terreno; }
    public void setTerreno(TipoTerreno terreno) { this.terreno = terreno; }

    public TipoObstaculo getObstaculo() { return this.obstaculo; }
    public void setObstaculo(TipoObstaculo obstaculo) { this.obstaculo = obstaculo; }

    // Enrutamiento de padres: Si se pide el objeto padre, se genera dinámicamente según la matriz de coordenadas
    public Nodo getPadre() {
        int f = posicion.getFila();
        int c = posicion.getColumna();
        int pf = matrizPadreFila[f][c];
        int pc = matrizPadreColumna[f][c];
        if (pf == -1 || pc == -1) return null;
        
        Nodo padreVirtual = new Nodo(new Coordenada(pf, pc));
        padreVirtual.setTerreno(Mapa.mapaTerrenos[pf][pc]);
        padreVirtual.setObstaculo(Mapa.mapaObstaculos[pf][pc]);
        return padreVirtual;
    }

    public void setPadre(Nodo padre) {
        int f = posicion.getFila();
        int c = posicion.getColumna();
        if (padre == null) {
            matrizPadreFila[f][c] = -1;
            matrizPadreColumna[f][c] = -1;
        } else {
            matrizPadreFila[f][c] = padre.getFila();
            matrizPadreColumna[f][c] = padre.getColumna();
        }
    }

    // ======================================================================
    //   MÉTODOS NATIVOS OBLIGATORIOS (Sincronizados con el paradigma)
    // ======================================================================

    @Override
    public int compareTo(Nodo otro) {
        return Double.compare(this.getF(), otro.getF());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Nodo otro = (Nodo) obj;
        return this.posicion.equals(otro.posicion);
    }

    @Override
    public int hashCode() {
        return posicion.hashCode();
    }

    @Override
    public String toString() {
        int f = posicion.getFila();
        int c = posicion.getColumna();
        return "Nodo" + posicion + " [g=" + String.format("%.2f", matrizG[f][c])
             + ", h=" + String.format("%.2f", matrizH[f][c])
             + ", f=" + String.format("%.2f", getF())
             + ", terreno=" + terreno.getNombre()
             + ", obstaculo=" + obstaculo.getNombre() + "]";
    }
}