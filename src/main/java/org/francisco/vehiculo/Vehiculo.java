package org.francisco.vehiculo;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Abstracta Vehiculo: Define la estructura base de todos los vehículos.
*/
/**
 * Insertar los comentarios
 *
 * Clase abstracta es una clase que no puede ser instanciada directamente,
 * es decir no se pueden crear objetos a partir de ella. Su principal pro-
 * pósito es servir como modelo o plantilla para que otras clases
 * hereden sus características.
 *
 * Las clases abstractas se utilizan cuando se quiere definir un comportamiento
 * común para un conjunto de clases relacionadas, pero dejando ciertos detalles
 * sin implementar, para que las subclases los definan según sus propias necesidades
 */
public abstract class Vehiculo {
    int velocidadActual; // Variable para almacenar la velocidad actual del vehículo
    int velocidadMaxima; // Variable para almacenar la velocidad máxima permitida

    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual; // Inicializa la velocidad actual
        this.velocidadMaxima = velocidadMaxima; // Inicializa la velocidad máxima
    }

    // Método para imprimir la velocidad actual y máxima
    public void imprimir() {
        // Imprime la velocidad actual
        System.out.println("Velocidad Actual: " + velocidadActual);
        // Imprime la velocidad máxima
        System.out.println("Velocidad Maxima: " + velocidadMaxima);
    }

    /**
     * Método abstracto que permite incrementar la velocidad de un
     * vehículo
     * @param velocidad Parámetro que define el incremento de la
     * velocidad de un vehículo
     *
     * Un método abstracto es aquel que se declara pero no se implementa dentro
     * de una clase abstracta. Su cuerpo es reemplazado por una declaración
     * vacía, y las clases hijas (subclases) son las responsables
     * de proporcionar la implementación concreta del método
     */
    abstract void acelerar(int velocidad); // Método abstracto para acelerar

    /**
     * Método abstracto que permite decrementar la velocidad de un vehiculo
     * @param velocidad Parámetro que define el decremento de la velocidad de un vehiculo
     */
    abstract void frenar(int velocidad); // Método abstracto para frenar
}