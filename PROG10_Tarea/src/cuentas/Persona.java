
package cuentas;

import java.io.Serializable;


/**
 * Clase que representa a una persona con nombre, apellidos y DNI.
 * Implementa la interfaz Imprimible para devolver información en formato de texto.
 * 
 * 
 * <EJERCICIO_1_PROG09>
 * Implementa Serializable para permitir que los objetos puedan ser
 * guardados y recuperados desde un fichero binario.
 * 
 * @author lainm
 */
public class Persona implements Imprimible, Serializable {

    private String nombre;
    private String apellidos;
    private String dni;
    
    /**
     * Constructor vacío de Persona.
     */
    public Persona (){}
    
    /**
     * Constructor de Persona que recibe los datos personales.
     * 
     * @param nombre Nombre de la persona
     * @param apellidos Apellidos de la persona
     * @param dni Documento Nacional de Identidad
     */
    public Persona(String nombre, String apellidos, String dni){
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.dni = dni;
    }
    
    /**
     * Establece el nombre de la persona.
     * 
     * @param nombre Nombre a asignar
     */
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    /**
     * Devuelve el nombre de la persona.
     * 
     * @return Nombre de la persona
     */
    public String getNombre(){
        return nombre;
    }
    
    /**
     * Establece los apellidos de la persona.
     * 
     * @param apellidos Apellidos a asignar
     */
    public void setApellidos(String apellidos){
        this.apellidos = apellidos;
    }
    
    /**
     * Devuelve los apellidos de la persona.
     * 
     * @return Apellidos de la persona
     */
    public String getApellidos(){
        return apellidos;
    }
    
    
    /**
     * Establece el DNI de la persona.
     * 
     * @param dni DNI a asignar
     */
    public void setDni(String dni){
        this.dni = dni;
    }
    
    /**
     * Devuelve el DNI de la persona.
     * 
     * @return DNI de la persona
     */
    public String getDni(){
        return dni;
    }
    
   
    /**
     * Devuelve una representación en cadena de la información de la persona.
     * 
     * @return Cadena con el nombre, apellidos y DNI de la persona
     */
    @Override
    public String devolverInfoString() {
        
        return nombre + " " + apellidos + " - " + dni;
        
    }
    
}
