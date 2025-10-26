
package cuentas;

import java.io.Serializable;

/**
 * Clase abstracta que representa una cuenta corriente.
 * Extiende de CuentaBancaria y se usa como base para tipos específicos de cuentas corrientes.
 *
 * <EJERCICIO_1_PROG09>
 * Implementa Serializable para permitir que los objetos puedan ser
 * guardados y recuperados desde un fichero binario.
 * 
 * @author lainm
 */
public abstract class CuentaCorriente extends CuentaBancaria implements Serializable {
    
    
    /**
     * Constructor de CuentaCorriente.
     * @param nombre Nombre del titular.
     * @param apellidos Apellidos del titular.
     * @param dni DNI del titular.
     * @param saldo Saldo inicial.
     * @param iban Código IBAN de la cuenta.
     */
    public CuentaCorriente(String nombre, String apellidos, String dni, double saldo, String iban) {
        super(nombre, apellidos, dni, saldo, iban);
        
    }
    
    
    
}
