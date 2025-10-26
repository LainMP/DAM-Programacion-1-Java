
package prog07_morchon_perez_lain;

import cuentas.CuentaAhorro;
import cuentas.CuentaBancaria;
import cuentas.CuentaCorrienteEmpresarial;
import cuentas.CuentaCorrientePersonal;

/**
 * Clase que representa un banco con funcionalidades para gestionar cuentas bancarias.
 * Permite abrir cuentas, listar cuentas, realizar ingresos, retiros y consultar información.
 * 
 * @author lainm
 */
public class Banco {
       
    private static final double interesRemunerado_min = 0.0;
    private static final double interesRemunerado_max = 9.9;
    private static final double maxDescubierto_min = 0.0;
    private static final double maxDescubierto_max = 9.9;
    private static final double interesDesc_min = 0.0;
    private static final double interesDesc_max = 999999.9;
    private static final double comisionDesc_min = 0.0;
    private static final double comisionDesc_max = 9.9;
    private static final double comisionMantenimiento_min = 0.0;
    private static final double comisionMantenimiento_max = 999.9;
    
    private final String codPais;
    private final String codBanco;
    private final String codSucursal;
  
    
    private static final int MAX_CUENTAS = 100;
    private int numCuentas;
    private CuentaBancaria [] cuentas;
    
    /**
     * Constructor del banco.
     * 
     * @param codPais Código del país (2 letras mayúsculas)
     * @param codBanco Código del banco (4 dígitos)
     * @param codSucursal Código de la sucursal (4 dígitos)
     */
    public Banco(String codPais, String codBanco, String codSucursal){
        cuentas = new CuentaBancaria [MAX_CUENTAS];
        numCuentas = 0;
        
        this.codPais = (codPais != null && codPais.matches("[A-Z]{2}")) ? codPais : "XX";
        this.codBanco = (codBanco != null && codBanco.matches("\\d{4}")) ? codBanco : "0000";
        this.codSucursal = (codSucursal != null && codSucursal.matches("\\d{4}")) ? codSucursal : "0000";
    }
    
    
    /**
     * Abre una nueva cuenta bancaria en el banco.
     * 
     * @param tipo Tipo de cuenta ("A" para ahorro, "P" para personal, "E" para empresa)
     * @param nombre Nombre del titular
     * @param apellidos Apellidos del titular
     * @param dni DNI del titular
     * @param saldo Saldo inicial
     * @return true si la cuenta fue creada, false si no fue posible
     */
    public boolean abrirCuenta(String tipo, String nombre, String apellidos, String dni, double saldo){
        
        if(numCuentas == MAX_CUENTAS){
            return false;
        }
        
        String iban = generarIban();
        
        if(tipo.equalsIgnoreCase("A")){
            double tipoInteres = calculaInteresRem();
            cuentas[numCuentas++] = new CuentaAhorro(nombre,apellidos, dni, saldo, iban, tipoInteres);
        }else if(tipo.equalsIgnoreCase("P")){
            double comisionMnto = calculaComisionMnto();
            cuentas[numCuentas++] = new CuentaCorrientePersonal(nombre, apellidos, dni, saldo, iban, comisionMnto);
        }else if(tipo.equalsIgnoreCase("E")){
            double maxDesc = calculaMaxDesc();
            double interesDesc = calculaInteresDesc();
            double comisionDesc = calculaComisionDesc();
            cuentas[numCuentas++] = new CuentaCorrienteEmpresarial(nombre, apellidos, dni,
            saldo,  iban,  maxDesc, interesDesc,
            comisionDesc);
        }else{
            return false;
        }
        return true;
        
    }
    
    /**
     * Lista todas las cuentas del banco.
     * 
     * @return Cadena con la información de las cuentas o null si no hay cuentas.
     */
    public String listadoCuentas(){
        if (numCuentas == 0){
            return null;
        }
        String cadena = "";
        for(CuentaBancaria cuenta : cuentas){
            if(cuenta != null){
                cadena += "- IBAN: " + cuenta.getIban() + 
                        "\n- Titular : "+ cuenta.getTitular().getNombre() + " " 
                        + cuenta.getTitular().getApellidos() 
                        + "\n- Saldo: " + String.format("%.2f", cuenta.getSaldo()) + " EUR\n";
                cadena += "--------------------\n";
            }
        }
        return cadena;
    }
    
    
    /**
     * Obtiene el índice de una cuenta en el array de cuentas a partir del IBAN.
     * 
     * @param iban IBAN de la cuenta
     * @return Índice de la cuenta o -1 si no se encuentra
     */
    int getIndiceCuenta(String iban){
        int indice=0;
        for(CuentaBancaria cuenta : cuentas){
            if(cuenta != null && iban.equals(cuenta.getIban())){                
                return indice;
            }
            indice++;
        }
        
        return -1;
    }
    
    /**
     * Devuelve la toda informacion de la cuenta a partir del IBAN.
     * 
     * @param iban IBAN de la cuenta
     * @return informacion de la cuenta en un String
     */
    public String informacionCuenta(String iban){
        int indice = getIndiceCuenta(iban);
        if(indice == -1){
            return null;
        }
        
        return cuentas[indice].devolverInfoString();
    }
    
    /**
     * Metodo para ingresar una cantidad en una cuenta.
     * 
     * @param iban IBAN de la cuenta
     * @param cantidad Cantidad a sumar al saldo de la cuenta
     * @return true o false dependiendo si se ha sumado bien la cantidad al saldo
     */
    public boolean ingresoCuenta(String iban, double cantidad){
        int indice = getIndiceCuenta(iban);
        if(indice == -1){
            return false;
        }
        if(cantidad<0){
            return false;
        }
        cuentas[indice].ingresar(cantidad);
        return true;        
    }
    
    /**
     * Realiza una retirada de dinero de una cuenta bancaria si es posible.
     * 
     * @param iban IBAN de la cuenta de la cual se desea retirar dinero.
     * @param cantidad Monto a retirar (debe ser positivo y no superar el saldo permitido).
     * @return true si la retirada se realizó con éxito, false si no fue posible.
     */
    public boolean retiradaCuenta(String iban, double cantidad){
        int indice = getIndiceCuenta(iban);
        if(indice == -1){
            return false;
        }
        if(cantidad<0){
            return false;
        }
        double saldoAnterior = cuentas[indice].getSaldo();
        cuentas[indice].retirar(cantidad);
        double saldoActual = cuentas[indice].getSaldo();
        return saldoAnterior > saldoActual;
    }
    
    /**
     * Obtiene el saldo de una cuenta bancaria dado su IBAN.
     * 
     * @param iban IBAN de la cuenta consultada.
     * @return Saldo de la cuenta o Double.MIN_VALUE si la cuenta no existe.
     */
    public double obtenerSaldo(String iban){
        int indice = getIndiceCuenta(iban);
        if(indice == -1){
            return Double.MIN_VALUE;//Retorna el valor minimo double porque -1
                                    // es un valor posible en una cuenta con descubierto
        }
        return cuentas[indice].getSaldo();
    }
    
    
    /**
     * Genera un número IBAN aleatorio basado en los códigos de país, banco y sucursal.
     * 
     * @return IBAN generado
     */
    public String generarIban(){
        String numCuenta=calculaCodCuenta();        
        String cod1=calculaCodControl1();
        String cod2=calculaCodControl2();   
        
        return codPais+cod1+codBanco+codSucursal+cod2+numCuenta;
    }
    
    /**
     * Método auxiliar para generar un código de cuenta aleatorio.
     * 
     * @return Código de cuenta generado
     */
    public String calculaCodCuenta(){
        String cadena ="";
        for(int i = 0; i<10; i++){
            int num = (int)(Math.random()*10);
            cadena += num;
        }
        return cadena;
    }
    
    /**
     * Método auxiliar para generar un código de control 1 aleatorio.
     * 
     * @return Código de control 1 generado
     */
    public String calculaCodControl1(){
        String cadena ="";
        for(int i = 0; i<2; i++){
            int num = (int)(Math.random()*10);
            cadena += num;
        }
        
        return cadena;
    }
    
    /**
     * Método auxiliar para generar un código de control 2 aleatorio.
     * 
     * @return Código de control 2 generado
     */
    public String calculaCodControl2(){
        String cadena ="";
        for(int i = 0; i<2; i++){
            int num = (int)(Math.random()*10);
            cadena += num;
        }        
        return cadena;
    }
    
    /**
     * Calcula un valor aleatorio dentro del rango de interés remunerado.
     * 
     * @return Valor de interés remunerado generado
     */
    public double calculaInteresRem(){
        return interesRemunerado_min +(Math.random()*(interesRemunerado_max - interesRemunerado_min));
    }
    
    /**
     * Calcula un valor aleatorio dentro del rango de máximo descubierto permitido.
     * 
     * @return Máximo descubierto generado
     */
    public double calculaMaxDesc(){
        return maxDescubierto_min + (Math.random()*(maxDescubierto_max - maxDescubierto_min));
    }
    
    /**
     * Calcula un valor aleatorio dentro del rango de comisión por descubierto.
     * 
     * @return Comisión por descubierto generada
     */
    public double calculaComisionDesc(){
        return comisionDesc_min + (Math.random()*(comisionDesc_max - comisionDesc_min));
    }
    
    /**
     * Calcula un valor aleatorio dentro del rango de interés por descubierto.
     * 
     * @return Interés por descubierto generado
     */
    public double calculaInteresDesc(){
        return interesDesc_min + (Math.random()*(interesDesc_max - interesDesc_min));
    }
    
    /**
     * Calcula un valor aleatorio dentro del rango de comisión por mantenimiento.
     * 
     * @return Comisión por mantenimiento generada
     */
    public double calculaComisionMnto(){
        return comisionMantenimiento_min + (Math.random()*(comisionMantenimiento_max - comisionMantenimiento_min));
            }
}
