package org.francisco.vehiculo;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Acuatico: Implementa un vehículo que se mueve por agua.
*/
public class Acuatico extends Vehiculo implements Motor, Vela {

    /**
     * Constructor de la calse Acuatico
     * @param velocidadActual Parámetro que define la velocidad actual de un vehiculo acuatico
     * @param velocidadMaxima Parámetro que define la velocidad
     * máxima permitida para un vehiculo acuatico
     */
    public Acuatico(int velocidadActual, int velocidadMaxima) {
        // Invocamos al constructor de la clase padre
        super(velocidadActual, velocidadMaxima); // Llama al constructor de Vehiculo
    }

    /**
     * Implementación del método abstracto acelerar heredado de Vehiculo
     * que permite incrementar la velocidad de un vehiculo acuático
     * @param velocidad Parámetro que define el incremento de +velocidad de un vehiculo acuático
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
     * Implementación del método abstracto frenar heredado de Vehiculo
     * que permite decrementar la velocidad de un vehiculo acuático
     * @param velocidad Parámetro que define el decremento de la
     * velocidad de un vehiculo acuático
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
     * heredado de Vehiculo que calcula las revoluciones de un motor como la multiplicación de su
     * fuerza por su radio
     * @param fuerza Parámetro que define la fuerza que tiene el motor
     * de un vehiculo acuático
     * @param radio Parámetro que define el radio del motor de un vehiculo acuático
     */
    @Override
    public int calcularRevolucionMotor(int fuerza, int radio) {
        return fuerza * radio; // Retorna la multiplicación (fuerza * radio)
    }

    /**
     * Implementación del método abstracto recomendarVelocidad
     * proveniente de la interfaz Vela que recomienda una determinada
     * velocidad del vehiculo de acuerdo a la velocidad del viento.
     * @param velocidadViento Parámetro que define la velocidad del
     * viento que influenciará en la velocidad actual del vehiculo
     */
    @Override
    public void recomedarVelocidad(int velocidadViento) {
        // Comprueba si la velocidad del viento es mayor a 10
        if (velocidadViento > 10) {
            velocidadActual = 0; // Si es mayor, establece la velocidad actual a 0
        }
    }
}
