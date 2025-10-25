package org.francisco.vehiculo;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Interfaz Vela: Define el comportamiento de los vehículos propulsados por viento.
*/
/**
 * Esta interfaz denominada Vela modela una superficie utilizada para
 * propulsar una embarcación mediante la acción del viento sobre ella.
 * La interfaz será implementada por la clase Acuatico
 */
public interface Vela {
    /**
     * Método abstracto que recomienda una determinada velocidad del vehiculo de
     * acuerdo a la velocidad del viento
     * @param velocidadViento Parámetro que define la velocidad del
     * viento que influenciará en la velocidad actual del vehiculo
     */
    void recomedarVelocidad(int velocidadViento); // Firma del método para recomendar velocidad
}