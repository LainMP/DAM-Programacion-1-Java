
package cuentas;

import java.io.Serializable;

/**
 * Clase que representa una Cuenta Corriente Personal.
 * Tiene una comisión de mantenimiento anual.
 * 
 * <EJERCICIO_1_PROG09>
 * Implementa Serializable para permitir que los objetos puedan ser
 * guardados y recuperados desde un fichero binario.
 * 
 * @author lainm
 */
public class CuentaCorrientePersonal extends CuentaCorriente implements Serializable {
    
    private double comisionMantenimiento;
    
    /**
     * Constructor de CuentaCorrientePersonal.
     * @param nombre Nombre del titular
     * @param apellidos Apellidos del titular
     * @param dni DNI del titular
     * @param saldo Saldo inicial
     * @param iban Código IBAN de la cuenta
     * @param comisionMantenimiento Comisión anual por mantenimiento
     */    
    public CuentaCorrientePersonal(String nombre, String apellidos, String dni, double saldo, String iban,
            double comisionMantenimiento){
        super(nombre, apellidos, dni, saldo, iban);
        this.comisionMantenimiento = Math.max(0, comisionMantenimiento);

        
    }

    /**
     * Obtiene la comisión de mantenimiento anual.
     * 
     * @return Comisión de mantenimiento en euros
     */
    public double getComisionMantenimiento() {
        return comisionMantenimiento;
    }

    
    /**
     * Establece la comisión de mantenimiento, asegurando que no sea negativa.
     * @param comisionMantenimiento Comisión anual en euros
     */    
    public void setComisionMantenimiento(double comisionMantenimiento) {
        
        if(comisionMantenimiento >= 0){
            this.comisionMantenimiento = comisionMantenimiento;
        }    
    }

    /**
     * Devuelve la información de la cuenta en formato de texto.
     * 
     * @return Información detallada de la cuenta
     */
    @Override
    public String devolverInfoString() {
        return super.devolverInfoString() + "\nTipo de cuenta: " 
                + getClass().getSimpleName() 
                + "\nComision de mantenimiento: " 
                + String.format("%.2f", comisionMantenimiento) + " EUR.";
    }
    
    
}
