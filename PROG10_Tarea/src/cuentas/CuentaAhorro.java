
package cuentas;

import java.io.Serializable;

/**
 * Clase que representa una cuenta de ahorro, que extiende de CuentaBancaria.
 * Incluye un atributo para el interés anual.
 *
 * <EJERCICIO_1_PROG09>
 * Implementa Serializable para permitir que los objetos puedan ser
 * guardados y recuperados desde un fichero binario.
 * 
 * @author lainm
 */
public class CuentaAhorro extends CuentaBancaria implements Serializable {

    private double interesAnual;
    
    /**
     * Constructor de CuentaAhorro.
     * @param nombre Nombre del titular de la cuenta.
     * @param apellidos Apellidos del titular de la cuenta.
     * @param dni DNI del titular de la cuenta.
     * @param saldo Saldo inicial de la cuenta.
     * @param iban Código IBAN de la cuenta.
     * @param interesAnual Interés anual aplicado a la cuenta.
     */
    public CuentaAhorro(String nombre, String apellidos, String dni, double saldo,
                        String iban, double interesAnual) {
        super(nombre, apellidos, dni, saldo, iban);
        this.interesAnual = Math.max(0, interesAnual);
    }

    /**
     * Obtiene el interés anual de la cuenta.
     * @return Valor del interés anual.
     */
    public double getInteresAnual() {
        return interesAnual;
    }

    /**
     * Establece el interés anual de la cuenta, asegurando que no sea negativo.
     * @param interesAnual Valor del interés anual.
     */
    public void setInteresAnual(double interesAnual) {
        if(interesAnual>=0){
            this.interesAnual = interesAnual;
        }
    }
    
    /**
     * Devuelve la información de la cuenta de ahorro, incluyendo su interés anual.
     * @return Cadena con la información de la cuenta.
     */
    @Override
    public String devolverInfoString(){
        return super.devolverInfoString() + "\nTipo de cuenta: "
                + getClass().getSimpleName()
                + "\nInteres anual: "
                + String.format("%.2f", interesAnual) + " EUR.";
    }
    
    
}
