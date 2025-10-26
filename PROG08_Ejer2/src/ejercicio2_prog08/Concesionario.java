
package ejercicio2_prog08;

import java.util.Scanner;
import java.time.LocalDate;
import util.Validaciones;
import ejercicio2_prog08.Vehiculo;

import java.util.TreeSet;


/**
 * Clase que representa un concesionario para gestionar vehículos de segunda mano.
 * 
 * 
 * 
 * @author lainm
 */
public class Concesionario {
    
    Scanner sc = new Scanner(System.in);

    /** 
     * <EJERCICIO 2>
     * se ha sustituido el array por TreeSet para almacenar los vehículos.
     * Se ha elegido TreeSet porque es una collecion ordenada mantiene los elementos 
     * en orden natural gracias a Comparable <Vehiculo> implementada en Vehiculo
     * y evita duplicados. 
     */
    private TreeSet<Vehiculo> vehiculos;
    
    public Concesionario() {
    this.vehiculos = new TreeSet<>();
    }


    /**
    * Devuelve el número actual de vehículos almacenados en el concesionario.
    * Adaptado para usar TreeSet.
    *
    * @return Número de vehículos almacenados.
    */
    public int getCantidadVehiculos() {
        return vehiculos.size();
    }
    
 //---------------------------------------------------------------------------------   
    /**
    * Busca un vehículo por matrícula ignorando mayúsculas.
    * Reescrito para TreeSet.
    *
    * @param matricula Matrícula del vehículo a buscar.
    * @return El objeto Vehiculo si se encuentra, o null si no existe.
    */
   public Vehiculo buscaVehiculo(String matricula) {
       for (Vehiculo v : vehiculos) {
           if (v.getMatricula().equalsIgnoreCase(matricula)) {
               return v;
           }
       }
       return null;
   }



 //--------------------------------------------------------------------------------------
    
   /**
    * Inserta un vehículo en el concesionario si no existe otro con la misma matrícula.
    * Utiliza un TreeSet que mantiene el orden automáticamente.
    *
    * @param vehiculo Vehículo a insertar.
    * @return 0 si se insertó correctamente, -2 si ya existía.
    */
   public int insertaVehiculo(Vehiculo vehiculo) {
       boolean insertado = vehiculos.add(vehiculo);
       return insertado ? 0 : -2;
   }





//----------------------------------------------------------------------------------------------

    /**
     * Muestra todos los vehículos almacenados en el concesionario en orden por matrícula.
     * Usa TreeSet para mantener los vehículos ordenados.
     */
    public void listarVehiculos() {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos registrados en el concesionario.");
            return;
        }

        int i = 1;
        for (Vehiculo vehiculo : vehiculos) {
            System.out.println("Vehículo [" + (i++) + "]");
            System.out.println("Marca: " + vehiculo.getMarca());
            System.out.println("Matrícula: " + vehiculo.getMatricula());
            System.out.println("Fecha de matriculación: " + vehiculo.getfMatriculacion());
            System.out.println("Kilómetros: " + vehiculo.getnKm());
            System.out.println("Descripción: " + vehiculo.getDescripcion());
            System.out.println("Precio: " + vehiculo.getPrecio());
            System.out.println("Propietario: " + vehiculo.getNombrePropietario());
            System.out.println("DNI del propietario: " + vehiculo.getDniPropietario());
            System.out.println("Tasación actual: " +
                vehiculo.getTasacion(LocalDate.now().getYear()));
            System.out.println();
        }
    }


//---------------------------------------------------------------------------------------

    /**
    * Actualiza los kilómetros de un vehículo si los nuevos son mayores.
    * Adaptado para TreeSet.
    *
    * @param matricula Matrícula del vehículo a actualizar.
    * @param nuevosKm Nuevos kilómetros a establecer.
    * @return 0 si se actualizó correctamente, -1 si no se encontró, -2 si los km no son válidos.
    */
   public int actualizarKm(String matricula, int nuevosKm) {
       Vehiculo v = buscaVehiculo(matricula);
       if (v == null) return -1;
       if (nuevosKm > v.getnKm()) {
           v.setnKm(nuevosKm);
           return 0;
       } else {
           return -2;
       }
   }



//-----------------------------------------------------------------------------------------------

    /**
    * Elimina un vehículo del concesionario según su matrícula.
    * Adaptado para estructura TreeSet.
    *
    * @param matricula Matrícula del vehículo a eliminar.
    * @return 0 si se eliminó correctamente, -1 si no se pudo y -2 si no se encontró.
    */
   public int eliminarVehiculo(String matricula) {
       Vehiculo aEliminar = buscaVehiculo(matricula);
       if (aEliminar == null) return -2;
       boolean eliminado = vehiculos.remove(aEliminar);
       return eliminado ? 0 : -1;
   }

   
    
//------------------------------------------------------------------------------------
    /**
   * Crea un objeto Vehiculo con los datos proporcionados, realizando validaciones.
   *
   * @param marca Marca del vehículo.
   * @param matricula Matrícula del vehículo (formato NNNNLLL).
   * @param fechaMatriculacion Fecha de matriculación del vehículo.
   * @param km Kilómetros del vehículo (debe ser mayor que 0).
   * @param descripcion Descripción del vehículo.
   * @param precio Precio del vehículo.
   * @param nombrePropietario Nombre del propietario (mínimo 1 nombre + 2 apellidos).
   * @param dni DNI del propietario (formato válido).
   * @return Vehiculo creado con los datos proporcionados y validados.
   * @throws IllegalArgumentException Si algún dato no cumple las validaciones.
   */
  public Vehiculo crearVehiculo(String marca, String matricula, LocalDate fechaMatriculacion,
                                int km, String descripcion, double precio,
                                String nombrePropietario, String dni) {

      Validaciones.validarMatricula(matricula);
      Validaciones.validarFechaMatricula(fechaMatriculacion);
      Validaciones.validarKm(km);
      Validaciones.validarNombrePropietario(nombrePropietario);
      Validaciones.validarDni(dni);

      return new Vehiculo(marca, matricula, fechaMatriculacion, km, descripcion, precio, nombrePropietario, dni);
  }

}
