package lainm.prog06_tarea;

import lainm.prog06_tarea.Concesionario;


import java.util.Scanner;

/**
 * Clase principal para gestionar el concesionario de vehículos.
 * Esta clase contiene el menú interactivo para realizar diversas operaciones
 * sobre los vehículos del concesionario, como insertar un vehículo, listar los 
 * vehículos, buscar un vehículo, modificar los kilómetros de un vehículo y 
 * eliminar un vehículo.
 * 
 * @author lainm
 */
public class PROG06_Tarea {

    // Instancia del Scanner para capturar entradas del usuario
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        // Instanciamos el objeto concesionario
        Concesionario concesionario = new Concesionario();
        
        int opcion;
        // Bucle principal del menú
        do {
            // Mostrar el menú de opciones
            System.out.println("\n---- MENÚ ----");
            System.out.println("1. Nuevo vehículo");
            System.out.println("2. Listar vehículos");
            System.out.println("3. Buscar vehículo");
            System.out.println("4. Modificar km del vehículo");
            System.out.println("5. Eliminar vehículo");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");
            
            // Capturamos la opción seleccionada
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiamos el buffer de entrada para el siguiente String

            // Procesamos la opción seleccionada
            switch (opcion) {
                case 1:
                    // Nuevo vehículo
                    // Llamamos al método de la clase Concesionario para insertar un vehículo
                    int result = concesionario.insertaVehiculo();
                    if (result == -1) {
                        System.out.println("El concesionario está lleno.");
                    } else if (result == -2) {
                        System.out.println("Ya existe un vehículo con esa matrícula.");
                    } else {
                        System.out.println("Vehículo insertado correctamente.");
                    }
                    break;

                case 2:
                    // Listar vehículos
                    // Verificamos si hay vehículos en el concesionario
                    if (concesionario.getCantidadVehiculos() == 0) {
                        System.out.println("No hay vehículos para listar.");
                    } else {
                        concesionario.listarVehiculos(); // Llamamos a listaVehiculos para mostrar los vehículos
                    }
                    break;

                case 3:
                    // Buscar vehículo
                    // Pedimos la matrícula del vehículo a buscar
                    System.out.print("Introduce la matrícula del vehículo a buscar: ");
                    String matriculaBuscar = sc.nextLine();
                    // Llamamos al método buscaVehiculo para obtener el resultado de la búsqueda
                    String resultadoBusqueda = concesionario.buscaVehiculo(matriculaBuscar);
                    if (resultadoBusqueda == null) {
                        System.out.println("Vehículo no encontrado.");
                    } else {
                        System.out.println(resultadoBusqueda); // Mostramos los detalles del vehículo
                    }
                    break;

                case 4:
                    // Modificar km del vehículo
                    // Pedimos la matrícula del vehículo y los nuevos kilómetros
                    System.out.print("Introduce la matrícula del vehículo a modificar: ");
                    String matriculaModificar = sc.nextLine();
                    System.out.print("Introduce el nuevo número de kilómetros: ");
                    int nuevoKm = sc.nextInt();
                    sc.nextLine(); // Limpiamos el buffer de entrada
                    // Llamamos al método actualizarKms para actualizar los kilómetros
                    boolean actualizado = concesionario.actualizarKm(matriculaModificar, nuevoKm);
                    if (actualizado) {
                        System.out.println("Kilómetros actualizados con éxito.");
                    } else {
                        System.out.println("No se pudo actualizar los kilómetros.");
                    }
                    break;

                case 5:
                    // Eliminar vehículo
                    // Pedimos la matrícula del vehículo a eliminar
                    System.out.print("Introduce la matrícula del vehículo a eliminar: ");
                    String matriculaEliminar = sc.nextLine();
                    // Llamamos al método eliminarVehiculo para intentar eliminar el vehículo
                    int resultadoEliminacion = concesionario.eliminarVehiculo(matriculaEliminar);
                    if (resultadoEliminacion == -1) {
                        System.out.println("El concesionario está vacío.");
                    } else if (resultadoEliminacion == -2) {
                        System.out.println("No se encontró el vehículo con esa matrícula.");
                    } else {
                        System.out.println("Vehículo eliminado correctamente.");
                    }
                    break;

                case 6:
                    // Salir del programa
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    // Opción inválida
                    System.out.println("Opción inválida, por favor selecciona una opción válida.");
                    break;
            }
        } while (opcion != 6); // El bucle se repite mientras no se elija la opción 6 (Salir)
    }
}
