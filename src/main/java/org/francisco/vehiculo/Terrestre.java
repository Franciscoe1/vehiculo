package org.francisco.vehiculo;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Terrestre: Implementa un vehículo que se mueve por tierra.
*/
public class Terrestre extends Vehiculo implements Motor {

    /**
     * Constructor de la clase Terrestre
     * @param velocidadActual Parámetro que define la velocidad actual de un vehiculo terrestre
     * @param velocidadMaxima Parámetro que define la velocidad máxima permitida para un
     * vehiculo terrestre
     */
    public Terrestre(int velocidadActual, int velocidadMaxima) {
        // Invoca al constructor de la clase padre
        super(velocidadActual, velocidadMaxima); // Llama al constructor de Vehiculo
    }

    /**
     * Implementación del método abstracto acelerar heredado de Vehiculo que permite incrementar la
     * velocidad de un vehiculo terrestre
     * @param velocidad Parámetro que define el incremento de la velocidad de un vehiculo terrestre
     */
    @Override
    public void acelerar(int velocidad) {
        int vel = velocidadActual + velocidad; // Calcula la nueva velocidad potencial
        // Comprueba si la nueva velocidad supera la máxima permitida
        if (vel > velocidadMaxima) {
            System.out.println("Supera la velocidad máxima permitida"); // Imprime mensaje de advertencia
        } else {
            velocidadActual = vel; // Actualiza la velocidad
        }
    }

    /**
     * Implementación del método abstracto frenar heredado de Vehiculo que permite
     * decrementar la velocidad de un vehiculo terrestre
     * @param velocidad Parámetro que define el decremento de la
     * velocidad de un vehiculo terrestre
     */
    @Override
    public void frenar(int velocidad) {
        int vel = velocidadActual - velocidad; // Calcula la nueva velocidad potencial
        // Comprueba si la nueva velocidad es negativa
        if (vel < 0) {
            System.out.println("La velocidad no puede ser negativa"); // Imprime mensaje de advertencia
        } else {
            velocidadActual = vel; // Actualiza la velocidad
        }
    }

    /**
     * Implementación del método abstracto calcularRevolucionesMotor
     * heredado de Vehiculo que calcula las revoluciones de un motor
     * como la multiplicación de su fuerza por su radio
     * @param fuerza Parámetro que define la fuerza del motor de un vehiculo
     * @param radio Parámetro que define el radio del motor de un vehiculo
     */
    @Override
    public int calcularRevolucionMotor(int fuerza, int radio) {
        return fuerza * radio; // Retorna la multiplicación (fuerza * radio)
    }
}