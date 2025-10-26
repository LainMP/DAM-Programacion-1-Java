
package cuentas;

import java.io.Serializable;

/**
 * Clase que representa una Cuenta Corriente Empresarial.
 * Permite descubierto con intereses y comisión.
 * 
 * < EJERCICIO_1_PROG09 >
 * Implementa Serializable para permitir que los objetos puedan ser
 * guardados y recuperados desde un fichero binario.
 * 
 * @author lainm
 */
public class CuentaCorrienteEmpresarial extends CuentaCorriente implements Serializable {

    private double maxDescubierto;
    private double interesDesc;
    private double comisionDesc;
    
    
    /**
     * Constructor de CuentaCorrienteEmpresarial.
     * 
     * @param nombre Nombre del titular
     * @param apellidos Apellidos del titular
     * @param dni DNI del titular
     * @param saldo Saldo inicial
     * @param iban Código IBAN de la cuenta
     * @param maxDescubierto Máximo descubierto permitido
     * @param interesDesc Interés por descubierto
     * @param comisionDesc Comisión por descubierto
     */
    public CuentaCorrienteEmpresarial(String nombre, String apellidos, String dni,
            double saldo, String iban, double maxDescubierto, double interesDesc,
            double comisionDesc) {
        super(nombre, apellidos, dni, saldo, iban);
        this.maxDescubierto = Math.max(0, maxDescubierto);
        this.interesDesc = Math.max(0, interesDesc);
        this.comisionDesc = Math.max(0, comisionDesc);
    }

    /**
     * Obtiene el máximo descubierto permitido.
     * 
     * @return Máximo descubierto en euros
     */
    public double getMaxDescubierto() {
        return maxDescubierto;
    }

    /**
     * Establece el máximo descubierto permitido, asegurando que sea no negativo.
     * 
     * @param maxDescubierto Máximo descubierto en euros
     */
    public void setMaxDescubierto(double maxDescubierto) {
        if(maxDescubierto >= 0){
            this.maxDescubierto = maxDescubierto;
        }  
    }

    /**
     * Obtiene el porcentaje de interés aplicado al descubierto.
     * 
     * @return Porcentaje de interés por descubierto
     */
    public double getInteresDesc() {
        return interesDesc;
    }

    
    /**
     * Establece el interés por descubierto, asegurando que no sea negativo.
     * @param interesDesc Porcentaje de interés aplicado al descubierto.
     */
    public void setInteresDesc(double interesDesc) {
        
        if(interesDesc >= 0){
            this.interesDesc = interesDesc;
        }    
    }

    /**
     * Obtiene la comisión fija aplicada por descubierto.
     * 
     * @return Comisión en euros
     */
    public double getComisionDesc() {
        return comisionDesc;
    }

    /**
     * Establece la comisión por descubierto, asegurando que no sea negativa.
     * @param comisionDesc Comisión fija aplicada por descubierto.
     */
    public void setComisionDesc(double comisionDesc) {
        if(comisionDesc >= 0){
            this.comisionDesc = comisionDesc;
        }   
    }

    /**
     * Retira dinero de la cuenta, permitiendo descubierto hasta el límite máximo permitido.
     * 
     * @param cantidad Cantidad a retirar
     */
    @Override
    public void retirar(double cantidad) {
        if(cantidad>0 && (getSaldo() - cantidad)>= -maxDescubierto){
            setSaldo(getSaldo() - cantidad);
        }
    }

    /**
     * Devuelve la información de la cuenta en formato de texto.
     * 
     * @return Información detallada de la cuenta
     */
    @Override
    public String devolverInfoString() {
        return super.devolverInfoString() + "\nTipo de cuenta: " + 
                getClass().getSimpleName() + "\nMaximo descubierto: " 
                + String.format("%.2f", maxDescubierto) + " EUR." 
                + "\nInteres por descubierto: " 
                + String.format("%.2f", interesDesc) 
                + "%" + "\nComision por descubierto: " 
                + String.format("%.2f", comisionDesc) + " EUR."; 
    }
    
    

}
