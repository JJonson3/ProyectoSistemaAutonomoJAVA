package com.mycompany.sistemanavegacion;

public class Prioridad {

    // ======================================================================
    //   CONFIGURACIÓN ESTRUCTURADA EN VECTORES PARALELOS (Estilo PSeInt)
    // ======================================================================
    // Almacenamiento centralizado indexado (Índice = Código de prioridad - 1)
    public static final String[] nombresPrioridades = {
        "Ruta mas rapida",
        "Ruta mas economica",
        "Menor consumo de bateria",
        "Ruta mas segura",
        "Ruta equilibrada"
    };

    public static final double[] pesosVelocidad = {2.0, 0.5, 0.5, 0.5, 1.0};
    public static final double[] pesosCosto     = {0.5, 2.0, 1.0, 0.8, 1.0};
    public static final double[] pesosBateria   = {0.5, 1.0, 2.5, 0.8, 1.0};
    public static final double[] pesosSeguridad = {0.3, 0.8, 0.8, 2.5, 1.0};

    // ======================================================================
    //   ATRIBUTOS DEL PARADIGMA ANTERIOR (Solo para compatibilidad de firma)
    // ======================================================================
    public int codigo;
    public String nombre;
    public double pesoVelocidad;
    public double pesoCosto;
    public double pesoBateria;
    public double pesoSeguridad;

    // ======================================================================
    //   CONSTRUCTOR PUENTE (Evita errores de sintaxis en herencias del motor)
    // ======================================================================
    public Prioridad(int codigo, String nombre, double pesoVelocidad, double pesoCosto,
                     double pesoBateria, double pesoSeguridad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.pesoVelocidad = pesoVelocidad;
        this.pesoCosto = pesoCosto;
        this.pesoBateria = pesoBateria;
        this.pesoSeguridad = pesoSeguridad;
    }

    // ======================================================================
    //   FUNCIONES PROCEDIMENTALES PURAS (Estilo Secuencial Puro)
    // ======================================================================

    /**
     * Evalúa y devuelve un contenedor estructurado mapeando la configuración 
     * de los vectores estáticos basándose únicamente en una ID entera.
     */
    public static Prioridad desdeCodigo(int codigo) {
        int indice = codigo - 1;

        // Validación procedimental de límites (Si no existe, retorna Ruta Equilibrada índice 4)
        if (indice < 0 || indice >= 5) {
            indice = 4; 
        }

        return new Prioridad(
            (indice + 1),
            nombresPrioridades[indice],
            pesosVelocidad[indice],
            pesosCosto[indice],
            pesosBateria[indice],
            pesosSeguridad[indice]
        );
    }

    /**
     * Mapeo estático directo para recuperar todos los elementos existentes en el catálogo.
     */
    public static Prioridad[] values() {
        Prioridad[] listaVirtual = new Prioridad[5];
        for (int i = 0; i < 5; i++) {
            listaVirtual[i] = desdeCodigo(i + 1);
        }
        return listaVirtual;
    }

    // ======================================================================
    //   MÉTODOS PUENTE DE RETORNO (Compatibilidad de Interfaz Exterior)
    // ======================================================================
    public int getCodigo() { return this.codigo; }
    public String getNombre() { return this.nombre; }
    public double getPesoVelocidad() { return this.pesoVelocidad; }
    public double getPesoCosto() { return this.pesoCosto; }
    public double getPesoBateria() { return this.pesoBateria; }
    public double getPesoSeguridad() { return this.pesoSeguridad; }

    @Override
    public String toString() {
        return this.codigo + ". " + this.nombre;
    }
}