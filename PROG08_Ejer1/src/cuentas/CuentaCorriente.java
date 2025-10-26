
package cuentas;

/**
 * Clase abstracta que representa una cuenta corriente.
 * Extiende de CuentaBancaria y se usa como base para tipos específicos de cuentas corrientes.
 *
 * @author lainm
 */
public abstract class CuentaCorriente extends CuentaBancaria {
    
    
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
