package org.francisco.vehiculo;
/*
 * Author = Francisco Escobar
 * Fecha = 25/10/2025
 Clase Main: punto de entrada del programa con ejemplos de uso.
*/
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // Inicialización de vehículos con sus velocidades iniciales y máximas
        Terrestre camioneta = new Terrestre(100, 250); // Crea una Camioneta (Terrestre: vActual=100, vMax=250)
        Acuatico motoAcuatica = new Acuatico(50, 110); // Crea una Moto Acuática (Acuatico: vActual=50, vMax=110)
        Scanner scanner = new Scanner(System.in); // Crea un objeto Scanner para leer la entrada
        int opcionPrincipal; // Variable para la selección del tipo de vehículo
        int opcionSecundaria; // Variable para la selección de operaciones

        Vehiculo vehiculoSeleccionado; // Variable para almacenar el vehículo elegido (Terrestre o Acuatico)

        System.out.println("--- BIENVENIDO AL SIMULADOR DE VEHÍCULOS ---");

        // Bucle de Selección Principal Tipo de Vehículo
        do {
            System.out.println("\n¿Con qué vehículo desea interactuar?"); // Menú de selección principal
            System.out.println("1. Camioneta (Terrestre)");
            System.out.println("2. Moto Acuática (Acuático)");
            System.out.println("0. Salir del programa");
            System.out.print("Seleccione una opción: ");

            // Manejo de la entrada (evita errores si el usuario ingresa texto)
            if (scanner.hasNextInt()) {
                opcionPrincipal = scanner.nextInt(); // Lee la opción
                scanner.nextLine(); // Consume el salto de línea pendiente
            } else {
                opcionPrincipal = -1; // Asigna un valor no válido
                scanner.nextLine(); // Consume la entrada inválida
            }

            switch (opcionPrincipal) { // Evalúa la selección principal
                case 1:
                    vehiculoSeleccionado = camioneta; // Asigna la camioneta
                    System.out.println("\nHas seleccionado la Camioneta.");
                    break;
                case 2:
                    vehiculoSeleccionado = motoAcuatica; // Asigna la moto acuática
                    System.out.println("\nHas seleccionado la Moto Acuática.");
                    break;
                case 0:
                    System.out.println("\nSaliendo del programa.");
                    scanner.close(); // Cierra el scanner
                    return; // Termina la ejecución del programa
                default:
                    System.out.println("\nOpción no válida. Inténtelo de nuevo.");
                    continue; // Vuelve al inicio del bucle do-while
            }

            // Bucle de Operaciones Específicas del Vehículo Seleccionado
            do {
                System.out.println("\n--- Menú de Operaciones (" + vehiculoSeleccionado.getClass().getSimpleName() + ") ---");

                // Opciones comunes disponibles en Vehiculo
                System.out.println("1. Imprimir estado (Vel. Actual/Máx)");
                System.out.println("2. Acelerar (+50)");
                System.out.println("3. Frenar (-20)");
                System.out.println("4. Calcular Revoluciones (Fuerza=1200, Radio=3)");

                // Opción específica de Acuatico solo se muestra si implementa Vela
                if (vehiculoSeleccionado instanceof Vela) { // Verifica si el vehículo implementa Vela
                    System.out.println("5. Recomendar Velocidad (Viento=20)");
                }

                System.out.println("9. Cambiar de Vehículo"); // Opción para volver al menú principal
                System.out.println("0. Salir del programa");
                System.out.print("Seleccione una operación: ");

                // Manejo de la entrada, evita errores si el usuario ingresa texto
                if (scanner.hasNextInt()) {
                    opcionSecundaria = scanner.nextInt(); // Lee la opción
                    scanner.nextLine(); // Consume el salto de línea pendiente
                } else {
                    opcionSecundaria = -1; // Asigna un valor no válido
                    scanner.nextLine(); // Consume la entrada inválida
                }

                switch (opcionSecundaria) { // Evalúa la operación secundaria
                    case 1:
                        vehiculoSeleccionado.imprimir(); // Llama al método imprimir
                        break;
                    case 2:
                        vehiculoSeleccionado.acelerar(50); // Llama al método acelerar
                        System.out.println("Aceleración aplicada. Nueva Velocidad: " + vehiculoSeleccionado.velocidadActual);
                        break;
                    case 3:
                        vehiculoSeleccionado.frenar(20); // Llama al método frenar
                        System.out.println("Freno aplicado. Nueva Velocidad: " + vehiculoSeleccionado.velocidadActual);
                        break;
                    case 4:
                        // Llama al método de la interfaz Motor
                        int rev = ((Motor) vehiculoSeleccionado).calcularRevolucionMotor(1200, 3);
                        System.out.println("Revoluciones del motor (1200*3): " + rev);
                        break;
                    case 5:
                        // Solo Acuatico puede tener esta opción
                        if (vehiculoSeleccionado instanceof Acuatico) {
                            ((Acuatico) vehiculoSeleccionado).recomedarVelocidad(20);
                            System.out.println("Recomendación por Viento (20) aplicada.");
                            System.out.println("Nueva Velocidad: " + vehiculoSeleccionado.velocidadActual);
                        } else {
                            System.out.println("Opción no válida para este vehículo."); // Mensaje de seguridad
                        }
                        break;
                    case 9:
                        System.out.println("Volviendo a la selección de vehículo..."); // Sale del bucle secundario
                        break;
                    case 0:
                        System.out.println("\nSaliendo del programa.");
                        scanner.close();
                        return; // Termina la ejecución del programa
                    default:
                        System.out.println("Operación no válida. Inténtelo de nuevo.");
                        break;
                }
            } while (opcionSecundaria != 9); // Condición para volver al menú principal (opciónPrincipal)
        } while (true);
    }
}