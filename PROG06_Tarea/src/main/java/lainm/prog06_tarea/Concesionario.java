package lainm.prog06_tarea;

import util.Validaciones;
import lainm.prog06_tarea.Vehiculo;

import java.util.Scanner;
import java.time.LocalDate;
/**
 * Clase que representa un concesionario para gestionar vehículos de segunda mano.
 * 
 * @author lainm
 */
public class Concesionario {
    
    Scanner sc = new Scanner(System.in);

    // Constante para el tamaño máximo del concesionario
    private static final int MAX_VEHICULOS = 50;

    // Array para almacenar los vehículos
    private Vehiculo[] vehiculos;

    // Contador de vehículos almacenados
    private int cantidadVehiculos;

    /**
     * Constructor que inicializa el array de vehículos y el contador.
     */
    public Concesionario() {
        this.vehiculos = new Vehiculo[MAX_VEHICULOS];
        this.cantidadVehiculos = 0;
    }

    // Getter para la cantidad de vehículos
    public int getCantidadVehiculos() {
        return cantidadVehiculos;
    }
    
 //---------------------------------------------------------------------------------   
    /**
    * Busca un vehículo en el concesionario por su matrícula.
    * 
    * @param matricula La matrícula del vehículo a buscar.
    * @return Los datos del vehículo en formato String, o null si no se encuentra.
    */
    public String buscaVehiculo(String matricula) {
    // Recorremos el array de vehículos
        for (int i = 0; i < cantidadVehiculos; i++) {
            if (vehiculos[i].getMatricula().equals(matricula)) {
                // Si encontramos la matrícula, devolvemos los datos del vehículo
                return "Marca: " + vehiculos[i].getMarca() +
                    ", Matrícula: " + vehiculos[i].getMatricula() +
                    ", Precio: " + vehiculos[i].getPrecio();
            }
        }
        // Si no encontramos el vehículo, devolvemos null
        return null;
    }

 //--------------------------------------------------------------------------------------
    
    /**
 * Método para insertar un vehículo en el concesionario.
 * Realiza las siguientes comprobaciones:
 * - Verifica si el concesionario está lleno (tiene 50 vehículos).
 * - Comprueba si ya existe un vehículo con la misma matrícula.
 * - Si pasa las validaciones, crea un nuevo vehículo y lo inserta en el concesionario.
 * 
 * @return int
 *         -1 si el concesionario está lleno (ya tiene 50 vehículos).
 *         -2 si la matrícula del vehículo ya existe.
 *         0 si el vehículo se inserta correctamente.
 */
public int insertaVehiculo() {
    // 1. Verificar si el concesionario está lleno
    if (getCantidadVehiculos() >= 50) {
        return -1; // El concesionario está lleno, no se puede insertar más vehículos
    }

    String matricula = "";
    boolean matriculaValida = false;

    // 2. Solicitar la matrícula y verificar si ya existe
    while (!matriculaValida) {
        System.out.println("Introduce la matrícula del vehículo (formato: NNNNLLL): ");
        matricula = sc.nextLine();
        
        try {
            // Validar la matrícula con el método de validación
            Validaciones.validarMatricula(matricula);
            matriculaValida = true; // Si pasa la validación, salir del bucle
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Mostrar mensaje de error si la matrícula es inválida
        }
    }
    
    // Comprobar si ya existe un vehículo con la misma matrícula
    for (int i = 0; i < getCantidadVehiculos(); i++) {
        if (vehiculos[i].getMatricula().equals(matricula)) {
            return -2; // La matrícula ya existe, no se puede insertar el vehículo
        }
    }
    
    // Si la matrícula no está registrada, indicamos que se puede continuar
    System.out.println("La matrícula no está registrada. Puedes continuar con la inserción del vehículo.");
    
    // 3. Crear el vehículo con el método crearVehiculo
    Vehiculo vehiculo = crearVehiculo(sc);

    // 4. Insertar el vehículo en el array de vehículos
    // Buscar la primera posición libre en el array de vehículos
    for (int i = 0; i < vehiculos.length; i++) {
        if (vehiculos[i] == null) {
            vehiculos[i] = vehiculo;  // Insertar el nuevo vehículo en la primera posición libre
            break;
        }
    }
    cantidadVehiculos++;


    // 5. Devolver 0 si todo ha ido bien
    return 0; // El vehículo se ha insertado correctamente
}


//----------------------------------------------------------------------------------------------

/**
 * Muestra una lista de todos los vehículos registrados en el concesionario,
 * mostrando los detalles de cada uno, como marca, matrícula, fecha de matriculación,
 * kilómetros recorridos, descripción, precio, propietario, DNI del propietario
 * y la tasación actual del vehículo.
 * 
 * Si no hay vehículos en el concesionario, se muestra un mensaje indicando que
 * no hay vehículos registrados.
 * 
 * El listado se muestra en el siguiente formato:
 * 
 * Vehículo: [i]               // Donde [i] es el índice del vehículo
 * Marca: [marca]              // Marca del vehículo
 * Matrícula: [matricula]      // Matrícula del vehículo
 * Fecha de matriculación: [fecha]  // Fecha de matriculación
 * Kilómetros: [kilometros]    // Número de kilómetros recorridos
 * Descripción: [descripcion]  // Descripción del vehículo
 * Precio: [precio]            // Precio del vehículo
 * Propietario: [propietario]  // Nombre del propietario
 * DNI del propietario: [dni] // DNI del propietario
 * Tasación actual: [tasacion] // Tasación actual del vehículo en el año actual
 * 
 * @see Vehiculo#getMarca()
 * @see Vehiculo#getMatricula()
 * @see Vehiculo#getfMatriculacion()
 * @see Vehiculo#getnKm()
 * @see Vehiculo#getDescripcion()
 * @see Vehiculo#getPrecio()
 * @see Vehiculo#getNombrePropietario()
 * @see Vehiculo#getDniPropietario()
 * @see Vehiculo#getTasacion(int)
 */
public void listarVehiculos() {
    // Verificar si hay vehículos en el concesionario
    if (getCantidadVehiculos() == 0) {
        System.out.println("No hay vehículos registrados en el concesionario.");
        return;
    }

    // Recorrer y mostrar los datos de todos los vehículos
    for (int i = 0; i < getCantidadVehiculos(); i++) {
        // Mostrar el encabezado con el índice del vehículo
        System.out.println("Vehículo: [" + (i + 1) + "]");
        
        // Obtener el vehículo actual
        Vehiculo vehiculo = vehiculos[i];
        
        // Mostrar todos los datos del vehículo
        System.out.println("Marca: " + vehiculo.getMarca());
        System.out.println("Matrícula: " + vehiculo.getMatricula());
        System.out.println("Fecha de matriculación: " + vehiculo.getfMatriculacion());
        System.out.println("Kilómetros: " + vehiculo.getnKm());
        System.out.println("Descripción: " + vehiculo.getDescripcion());
        System.out.println("Precio: " + vehiculo.getPrecio());
        System.out.println("Propietario: " + vehiculo.getNombrePropietario());
        System.out.println("DNI del propietario: " + vehiculo.getDniPropietario());
        
        // Mostrar la tasación del vehículo en el año actual
        int tasacionActual = vehiculo.getTasacion(LocalDate.now().getYear());
        System.out.println("Tasación actual: " + tasacionActual);
        
        // Espacio en blanco para separar los vehículos
        System.out.println();
    }
}

//---------------------------------------------------------------------------------------

/**
 * Actualiza el número de kilómetros de un vehículo en el concesionario.
 * Busca el vehículo utilizando la matrícula proporcionada y, si lo encuentra,
 * actualiza los kilómetros con el valor especificado.
 * 
 * @param matricula La matrícula del vehículo cuyo número de kilómetros se desea actualizar.
 * @param nuevosKm El nuevo número de kilómetros a asignar al vehículo.
 * @return true si los kilómetros fueron actualizados con éxito, 
 *         false si no se encontró el vehículo o no se pudo actualizar.
 */
public boolean actualizarKm(String matricula, int nuevosKm) {
    // Buscar el vehículo en el concesionario por la matrícula proporcionada
    for (int i = 0; i < getCantidadVehiculos(); i++) {
        Vehiculo vehiculo = vehiculos[i];
        
        // Comprobar si la matrícula del vehículo coincide con la buscada
        if (vehiculo.getMatricula().equals(matricula)) {
            // Si los kilómetros nuevos son mayores que los actuales, actualizar
            if (nuevosKm > vehiculo.getnKm()) {
                vehiculo.setnKm(nuevosKm);  // Actualiza los kilómetros
                System.out.println("Kilómetros actualizados con éxito.");
                return true;  // Devolver true si la actualización fue exitosa
            } else {
                System.out.println("El número de kilómetros no puede ser menor que el actual.");
                return false;  // Si los nuevos km son menores o iguales a los actuales, no actualizar
            }
        }
    }

    // Si no se encuentra un vehículo con la matrícula proporcionada
    System.out.println("No se encontró un vehículo con la matrícula: " + matricula);
    return false;  // Devolver false si no se encontró el vehículo
}

//-----------------------------------------------------------------------------------------------

/**
 * Elimina un vehículo del concesionario buscando por su matrícula.
 * Si no hay vehículos en el concesionario, devuelve -1. Si no se encuentra un vehículo
 * con la matrícula proporcionada, devuelve -2. Si la eliminación es exitosa, se
 * coloca el último vehículo en la posición del vehículo a eliminar, se reemplaza 
 * el último vehículo por null y se decrementa el número de vehículos.
 * 
 * @param matricula La matrícula del vehículo a eliminar.
 * @return -1 si no hay vehículos en el concesionario, 
 *         -2 si no se encuentra el vehículo con la matrícula proporcionada,
 *         0 si la eliminación fue exitosa.
 */
public int eliminarVehiculo(String matricula) {
    // Comprobar si no hay vehículos en el concesionario
    if (getCantidadVehiculos() == 0) {
        System.out.println("No hay vehículos para eliminar.");
        return -1;  // No hay vehículos en el concesionario
    }

    // Buscar el vehículo con la matrícula proporcionada
    for (int i = 0; i < getCantidadVehiculos(); i++) {
        Vehiculo vehiculo = vehiculos[i];
        
        // Si se encuentra el vehículo con la matrícula especificada
        if (vehiculo.getMatricula().equals(matricula)) {
            // Reemplazar el vehículo eliminado con el último vehículo
            vehiculos[i] = vehiculos[getCantidadVehiculos() - 1];
            // Colocar null en la última posición
            vehiculos[getCantidadVehiculos() - 1] = null;
            // Decrementar la cantidad de vehículos
            cantidadVehiculos--;
            System.out.println("Vehículo con matrícula " + matricula + " eliminado con éxito.");
            return 0;  // Devolver 0 si la eliminación fue exitosa
        }
    }

    // Si no se encuentra el vehículo con la matrícula especificada
    System.out.println("No se encontró un vehículo con la matrícula: " + matricula);
    return -2;  // Devolver -2 si no se encuentra el vehículo
}



    
    
    
    
    
    
    
//------------------------------------------------------------------------------------
    /**
 * Método para crear un objeto Vehiculo solicitando los datos al usuario.
 * Realiza validaciones de entrada para asegurar la consistencia de los datos.
 * Si algún dato es incorrecto, se vuelve a pedir hasta que sea válido.
 *
 * @return Objeto vehiculo creado con los datos proporcionados por el usuario.
 */
public Vehiculo crearVehiculo(Scanner sc) {
    
    Vehiculo vehiculo = new Vehiculo(); // Creamos el objeto Vehiculo

    // Solicitar y asignar la marca del vehículo
    System.out.println("Introduce la marca del vehículo: ");
    vehiculo.setMarca(sc.nextLine());

    // Validar y solicitar matrícula
    boolean matriculaValida = false;
    while (!matriculaValida) {
        System.out.println("Introduce la matrícula del vehículo (Formato: NNNNLLL): ");
        String matricula = sc.nextLine();
        try {
            Validaciones.validarMatricula(matricula); // Validamos el formato de la matrícula
            vehiculo.setMatricula(matricula); // Si es válida, la asignamos
            matriculaValida = true; // Salimos del bucle si la matrícula es válida
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Mostramos el mensaje de error en caso de matrícula inválida
        }
    }

    // Validar y solicitar fecha de matriculación
    boolean fechaValida = false;
    LocalDate fechaMatricula = null;
    while (!fechaValida) {
        System.out.println("Introduce la fecha de matriculación del vehículo (formato: aaaa-MM-dd): ");
        String fechaStr = sc.nextLine();
        try {
            fechaMatricula = LocalDate.parse(fechaStr); // Intentamos parsear la fecha
            Validaciones.validarFechaMatricula(fechaMatricula); // Validamos que la fecha sea anterior a la actual
            vehiculo.setfMatriculacion(fechaMatricula); // Si es válida, la asignamos
            fechaValida = true; // Salimos del bucle si la fecha es válida
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Mostramos el mensaje de error si la fecha es inválida
        } catch (Exception e) {
            System.out.println("Por favor, ingresa una fecha en el formato correcto (aaaa-MM-dd).");
        }
    }

    // Validar y solicitar el número de kilómetros
    int km = -1;
    while (km <= 0) {
        System.out.println("Introduce el número de kilómetros del vehículo: ");
        try {
            km = Integer.parseInt(sc.nextLine()); // Leemos el número de kilómetros
            Validaciones.validarKm(km); // Validamos los kilómetros
            vehiculo.setnKm(km); // Si es válido, lo asignamos
        } catch (NumberFormatException e) {
            System.out.println("Por favor, ingresa un número válido para los kilómetros.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Mostramos el mensaje de error si los kilómetros no son válidos
        }
    }

    // Solicitar y asignar la descripción del vehículo
    System.out.println("Introduce una descripción del vehículo: ");
    vehiculo.setDescripcion(sc.nextLine());

    // Solicitar y asignar el precio del vehículo
    System.out.println("Introduce el precio del vehículo: ");
    vehiculo.setPrecio(Double.parseDouble(sc.nextLine())); // No se requiere validación para el precio

    // Validar y solicitar el nombre del propietario
    boolean propietarioValido = false;
    while (!propietarioValido) {
        System.out.println("Introduce el nombre del propietario: ");
        String nombre = sc.nextLine();
        try {
            Validaciones.validarNombrePropietario(nombre); // Validamos el nombre del propietario
            vehiculo.setNombrePropietario(nombre); // Si es válido, lo asignamos
            propietarioValido = true; // Salimos del bucle si el nombre es válido
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Mostramos el mensaje de error si el nombre no es válido
        }
    }

    // Validar y solicitar el DNI del propietario
    boolean dniValido = false;
    while (!dniValido) {
        System.out.println("Introduce el DNI del propietario: ");
        String dni = sc.nextLine();
        try {
            Validaciones.validarDni(dni); // Validamos el DNI
            vehiculo.setDniPropietario(dni); // Si es válido, lo asignamos
            dniValido = true; // Salimos del bucle si el DNI es válido
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Mostramos el mensaje de error si el DNI no es válido
        }
    }

    // Devolvemos el objeto Vehiculo creado con todos los datos
    return vehiculo;
}

}
