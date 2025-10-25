package org.francisco.vehiculo;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Interfaz Motor: Define el comportamiento de los motores.
*/
/**
 * Esta interfaz denominada Motor modela un motor que será implementado por las
 * clases Terrestre y Acuatico
 */
public interface Motor {
    /**
     * Método abstracto que permite calcular las revoluciones de un motor a partir de la fuerza y radio
     * del motor
     * @param fuerza Parámetro que define la fuerza del motor de un vehiculo
     * @param radio Parámetro que define el radio del motor de un vehiculo
     */
    int calcularRevolucionMotor(int fuerza, int radio); // Firma del método para calcular revoluciones
}