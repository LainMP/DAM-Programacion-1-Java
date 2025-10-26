
package cuentas;

import java.io.Serializable;


/**
 * Clase abstracta que representa una cuenta bancaria genérica.
 * Implementa la interfaz Imprimible para devolver información en formato de texto.
 * 
 * <EJERCICIO_1_PROG09>
 * Implementa Serializable para permitir que los objetos puedan ser
 * guardados y recuperados desde un fichero binario.
 *
 * @author lainm
 */
public abstract class CuentaBancaria implements Imprimible, Serializable{

    private Persona titular;
    private double saldo;
    private String iban;
    
    /**
     * Constructor de CuentaBancaria que recibe datos del titular sin usar Persona.
     * @param nombre Nombre del titular
     * @param apellidos Apellidos del titular
     * @param dni DNI del titular
     * @param saldo Saldo inicial
     * @param iban Código IBAN de la cuenta
     */

    public CuentaBancaria(String nombre, String apellidos, String dni, double saldo, String iban) {
        this.titular = new Persona(nombre, apellidos, dni);
        this.saldo = saldo;
        this.iban = iban;
    }

    /**
     * Obtiene el titular de la cuenta.
     * @return Objeto Persona que representa al titular.
     */
    public Persona getTitular() {
        return titular;
    }

    /**
     * Modifica el titular de la cuenta.
     * @param nombre Nuevo nombre del titular.
     * @param apellidos Nuevos apellidos del titular.
     * @param dni Nuevo DNI del titular.
     */
    public void setTitular(String nombre, String apellidos, String dni) {
        this.titular = new Persona(nombre, apellidos, dni);
    }

    /**
     * Obtiene el saldo de la cuenta.
     * @return Saldo actual de la cuenta.
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Modifica el saldo de la cuenta.
     * @param saldo Nuevo saldo de la cuenta.
     */
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    /**
     * Obtiene el código IBAN de la cuenta.
     * @return Código IBAN de la cuenta.
     */
    public String getIban() {
        return iban;
    }

    /**
     * Modifica el código IBAN de la cuenta.
     * @param iban Nuevo código IBAN de la cuenta.
     */
    public void setIban(String iban) {
        this.iban = iban;
    }
    
    /**
     * Método para ingresar dinero en la cuenta.
     * @param cantidad a ingresar (debe ser positivo)
     */
    public void ingresar(double cantidad){
        if(cantidad > 0){
            saldo += cantidad;
        }
    }
    
    /**
     * Retira una cantidad de dinero de la cuenta, siempre que el saldo sea suficiente.
     * Este método no devuelve ningún valor ni muestra mensajes en consola.
     * La validación de si la operación fue exitosa debe realizarse en la clase Banco.
     *
     * @param cantidad Cantidad de dinero a retirar (debe ser positiva y no 
     * mayor que el saldo disponible).
     */
    
    public void retirar(double cantidad){
        if(cantidad > 0 && cantidad <= saldo){
            saldo -=cantidad;
        }
    }
    

    /**
     * Devuelve la información de la cuenta en formato de texto.
     * @return Cadena con la información de la cuenta.
     */
    @Override
    public  String devolverInfoString(){
    
        return "Titular: "+titular.devolverInfoString() + 
                "\n IBAN: " + iban + "\nSaldo: " + saldo;
    }
    
    
    
}
