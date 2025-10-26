
package ejercicio2_prog08;

import java.util.Scanner;
import java.time.LocalDate;
import util.Validaciones;

/**
 *
 * @author lainm
 */
public class Ejercicio2_PROG08 {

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
                    nuevoVehiculo(concesionario, sc);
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
                    buscarVehiculo(concesionario, sc);
                    break;


                case 4:
                    modificarKm(concesionario, sc);
                    break;

                case 5:
                    eliminarVehiculo(concesionario, sc);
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
    
    
        /**
     * Solicita todos los datos necesarios al usuario, valida la información y 
     * crea e inserta un nuevo vehículo en el concesionario.
     *
     * @param concesionario Objeto Concesionario donde se insertará el vehículo.
     * @param sc Scanner para capturar la entrada del usuario.
     */
    public static void nuevoVehiculo(Concesionario concesionario, Scanner sc) {
        String marca = "";
        String matricula = "";
        LocalDate fechaMatriculacion = null;
        int km = 0;
        String descripcion = "";
        double precio = 0;
        String nombrePropietario = "";
        String dni = "";

        try {
            System.out.print("Introduce la matrícula del vehículo (formato: NNNNLLL): ");
            matricula = sc.nextLine();
            Validaciones.validarMatricula(matricula);

            if (concesionario.buscaVehiculo(matricula) != null) {
                System.out.println("Ya existe un vehículo con esa matrícula.");
                return;
            }

            System.out.print("Introduce la marca: ");
            marca = sc.nextLine();

            System.out.print("Introduce la fecha de matriculación (aaaa-MM-dd): ");
            fechaMatriculacion = LocalDate.parse(sc.nextLine());
            Validaciones.validarFechaMatricula(fechaMatriculacion);

            System.out.print("Introduce los kilómetros: ");
            km = Integer.parseInt(sc.nextLine());
            Validaciones.validarKm(km);

            System.out.print("Introduce la descripción: ");
            descripcion = sc.nextLine();

            System.out.print("Introduce el precio: ");
            precio = Double.parseDouble(sc.nextLine());

            System.out.print("Introduce el nombre del propietario: ");
            nombrePropietario = sc.nextLine();
            Validaciones.validarNombrePropietario(nombrePropietario);

            System.out.print("Introduce el DNI del propietario: ");
            dni = sc.nextLine();
            Validaciones.validarDni(dni);

            // Crear e insertar el vehículo
            Vehiculo vehiculo = concesionario.crearVehiculo(
                marca, matricula, fechaMatriculacion, km, descripcion, precio, nombrePropietario, dni
            );

            int resultado = concesionario.insertaVehiculo(vehiculo);

            if (resultado == -1) {
                System.out.println("El concesionario está lleno.");
            } else if (resultado == 0) {
                System.out.println("Vehículo insertado correctamente.");
            } else {
                System.out.println("Error al insertar el vehículo.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Error de validación: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }
    
    
        /**
     * Solicita al usuario una matrícula y un nuevo valor de kilómetros,
     * y actualiza el vehículo correspondiente si se encuentra y los kilómetros son válidos.
     *
     * Muestra mensajes por pantalla según el resultado:
     * - Si no se encuentra el vehículo.
     * - Si los nuevos kilómetros no son válidos.
     * - Si la actualización fue correcta.
     *
     * @param concesionario El concesionario donde se encuentra el vehículo.
     * @param sc Scanner para capturar la entrada del usuario.
     */
    public static void modificarKm(Concesionario concesionario, Scanner sc) {
        System.out.print("Introduce la matrícula del vehículo a modificar: ");
        String matriculaModificar = sc.nextLine();

        System.out.print("Introduce el nuevo número de kilómetros: ");
        int nuevoKm;

        try {
            nuevoKm = Integer.parseInt(sc.nextLine());

            int resultado = concesionario.actualizarKm(matriculaModificar, nuevoKm);

            if (resultado == 0) {
                System.out.println("Kilómetros actualizados con éxito.");
            } else if (resultado == -1) {
                System.out.println("No se encontró un vehículo con esa matrícula.");
            } else if (resultado == -2) {
                System.out.println("Los kilómetros nuevos no pueden ser menores o iguales que los actuales.");
            } else {
                System.out.println("Error inesperado al actualizar.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Por favor, introduce un número válido para los kilómetros.");
        }
    }
    
     /**
     * Solicita al usuario una matrícula y elimina el vehículo correspondiente
     * si existe en el concesionario.
     *
     * Muestra mensajes según el resultado:
     * - Si no hay vehículos.
     * - Si no se encuentra la matrícula.
     * - Si la eliminación fue exitosa.
     *
     * @param concesionario El concesionario donde se eliminará el vehículo.
     * @param sc Scanner para capturar la entrada del usuario.
     */
    public static void eliminarVehiculo(Concesionario concesionario, Scanner sc) {
        System.out.print("Introduce la matrícula del vehículo a eliminar: ");
        String matriculaEliminar = sc.nextLine();

        int resultado = concesionario.eliminarVehiculo(matriculaEliminar);

        switch (resultado) {
            case -1:
                System.out.println("El concesionario está vacío.");
                break;
            case -2:
                System.out.println("No se encontró un vehículo con esa matrícula.");
                break;
            case 0:
                System.out.println("Vehículo eliminado correctamente.");
                break;
            default:
                System.out.println("Error inesperado al eliminar el vehículo.");
                break;
        }
    }

     /**
     * Solicita una matrícula al usuario y muestra los datos del vehículo
     * correspondiente si se encuentra en el concesionario.
     *
     * @param concesionario El concesionario donde buscar el vehículo.
     * @param sc Scanner para capturar la entrada del usuario.
     */
    public static void buscarVehiculo(Concesionario concesionario, Scanner sc) {
        System.out.print("Introduce la matrícula del vehículo a buscar: ");
        String matriculaBuscar = sc.nextLine();

        Vehiculo vehiculoEncontrado = concesionario.buscaVehiculo(matriculaBuscar);

        if (vehiculoEncontrado == null) {
            System.out.println("Vehículo no encontrado.");
        } else {
            System.out.println("Marca: " + vehiculoEncontrado.getMarca());
            System.out.println("Matrícula: " + vehiculoEncontrado.getMatricula());
            System.out.println("Fecha de matriculación: " + vehiculoEncontrado.getfMatriculacion());
            System.out.println("Kilómetros: " + vehiculoEncontrado.getnKm());
            System.out.println("Descripción: " + vehiculoEncontrado.getDescripcion());
            System.out.println("Precio: " + vehiculoEncontrado.getPrecio());
            System.out.println("Propietario: " + vehiculoEncontrado.getNombrePropietario());
            System.out.println("DNI del propietario: " + vehiculoEncontrado.getDniPropietario());
            System.out.println("Tasación actual: " +
                vehiculoEncontrado.getTasacion(LocalDate.now().getYear()));
        }
    }



}
