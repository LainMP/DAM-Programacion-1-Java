
package prog08_ejer1;

import cuentas.CuentaAhorro;
import cuentas.CuentaBancaria;
import cuentas.CuentaCorrienteEmpresarial;
import cuentas.CuentaCorrientePersonal;

import java.util.TreeMap;

import java.io.*;
import java.util.Set;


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
  
    /**
     * <EJERCICIO 1.1>
     * Mapa dinamico y ordenado para almacenar las cuentas bancarias del banco.
     * Se ha elegido TreeMap porque permite mantener las cuentas ordenadas por IBAN
     * de forma automática y acceder a ellas rápidamente por clave.
     */
    private TreeMap<String, CuentaBancaria> cuentas;
    
    /**
     * Constructor del banco.
     * 
     * @param codPais Código del país (2 letras mayúsculas)
     * @param codBanco Código del banco (4 dígitos)
     * @param codSucursal Código de la sucursal (4 dígitos)
     */
    public Banco(String codPais, String codBanco, String codSucursal){
        this.cuentas = new TreeMap<>();

        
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
    public boolean abrirCuenta(String tipo, String nombre, String apellidos, String dni, double saldo) {
        String iban = generarIban(); 
        CuentaBancaria cuenta = null;

        if (tipo.equalsIgnoreCase("A")) {
            double interes = calculaInteresRem();
            cuenta = new CuentaAhorro(nombre, apellidos, dni, saldo, iban, interes);
        } else if (tipo.equalsIgnoreCase("P")) {
            double comision = calculaComisionMnto();
            cuenta = new CuentaCorrientePersonal(nombre, apellidos, dni, saldo, iban, comision);
        } else if (tipo.equalsIgnoreCase("E")) {
            double maxDesc = calculaMaxDesc();
            double interesDesc = calculaInteresDesc();
            double comisionDesc = calculaComisionDesc();
            cuenta = new CuentaCorrienteEmpresarial(nombre, apellidos, dni, saldo, iban, maxDesc, interesDesc, comisionDesc);
        } else {
            return false;
        }

        if (cuentas.containsKey(iban)) return false;
        cuentas.put(iban, cuenta);
        return true;
    }

    
    /**
     * Devuelve una cadena con el listado completo de cuentas.
     * 
     * @return String con el listado o null si no hay cuentas.
     */
    public String listadoCuentas() {
        if (cuentas.isEmpty()) return null;

        StringBuilder cadena = new StringBuilder();
        for (CuentaBancaria cuenta : cuentas.values()) {
            cadena.append("- IBAN: ").append(cuenta.getIban())
                  .append("\n- Titular : ").append(cuenta.getTitular().getNombre()).append(" ")
                  .append(cuenta.getTitular().getApellidos())
                  .append("\n- Saldo: ").append(String.format("%.2f", cuenta.getSaldo())).append(" EUR\n")
                  .append("--------------------\n");
        }
        return cadena.toString();
    }
    
    
    /**
     * Devuelve la cuenta bancaria asociada al IBAN dado.
     *
     * @param iban IBAN de la cuenta a buscar.
     * @return La cuenta si existe, o null si no se encuentra.
     */
    public CuentaBancaria obtenerCuenta(String iban) {
        return cuentas.get(iban);
    }


    
    /**
     * Devuelve la información de una cuenta bancaria por IBAN.
     * 
     * @param iban El IBAN de la cuenta a consultar.
     * @return Cadena con la información o null si no se encuentra.
     */
    public String informacionCuenta(String iban) {
        CuentaBancaria cuenta = cuentas.get(iban);
        if (cuenta == null) return null;
        return cuenta.devolverInfoString();
    }

    
    /**
     * Realiza un ingreso en la cuenta especificada por IBAN.
     * 
     * @param iban El IBAN de la cuenta.
     * @param cantidad Cantidad a ingresar.
     * @return true si se realizó correctamente, false si no existe o la cantidad no es válida.
     */
    public boolean ingresoCuenta(String iban, double cantidad) {
        CuentaBancaria cuenta = cuentas.get(iban);
        if (cuenta == null || cantidad < 0) return false;
        cuenta.ingresar(cantidad);
        return true;
    }

    
    /**
     * Realiza una retirada de la cuenta especificada por IBAN.
     * 
     * @param iban El IBAN de la cuenta.
     * @param cantidad Cantidad a retirar.
     * @return true si se retiró algo, false si no se pudo retirar o no existía.
     */
    public boolean retiradaCuenta(String iban, double cantidad) {
        CuentaBancaria cuenta = cuentas.get(iban);
        if (cuenta == null || cantidad < 0) return false;
        double saldoAnterior = cuenta.getSaldo();
        cuenta.retirar(cantidad);
        return cuenta.getSaldo() < saldoAnterior;
    }
    
    /**
     * Devuelve el saldo de una cuenta según el IBAN.
     * 
     * @param iban IBAN de la cuenta.
     * @return El saldo o Double.MIN_VALUE si la cuenta no existe.
     */
    public double obtenerSaldo(String iban) {
        CuentaBancaria cuenta = cuentas.get(iban);
        if (cuenta == null) return Double.MIN_VALUE;
        return cuenta.getSaldo();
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
    
//----------------<<EJERCICIO 1.2>>------------------------------------
    /**
     * Elimina la cuenta bancaria asociada al IBAN proporcionado.
     * 
     * @param iban El IBAN de la cuenta que se desea eliminar.
     * @return true si la cuenta existía y se eliminó correctamente,
     * false si no se encontró ninguna cuenta con ese IBAN.
     */
    public boolean eliminarCuenta(String iban) {
        return cuentas.remove(iban) != null;
    }
    
//----------------<<EJERCICIO_1_PROG09>>------------------------------------
    /**
     * Carga el mapa de cuentas desde un fichero binario si existe.
     * Si el fichero no se encuentra, se mantiene el mapa actual vacio.
     * El fichero esperado es: datoscuentasbancarias_lain.dat
     */
    public void cargarCuentasDesdeFichero() {
        File fichero = new File("datoscuentasbancarias_lain.dat");

        if (fichero.exists()) {
            try {
                FileInputStream fis = new FileInputStream(fichero);
                ObjectInputStream ois = new ObjectInputStream(fis);

                TreeMap<String, CuentaBancaria> mapaLeido =
                    (TreeMap<String, CuentaBancaria>) ois.readObject();

                this.cuentas = mapaLeido;

                ois.close();
                System.out.println("Cuentas cargadas correctamente desde el fichero.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error al cargar el fichero de cuentas: " + e.getMessage());
            }
        } else {
            System.out.println("No existe fichero de cuentas. Se iniciará con un banco vacio.");
        }
    }
    
    /**
     * Guarda el mapa de cuentas actual en un fichero binario.
     * El fichero generado se llamará: datoscuentasbancarias_lain.dat
     * Este método debe llamarse al finalizar la aplicación.
     */
    public void guardarCuentasEnFichero() {
        try {
            FileOutputStream fos = new FileOutputStream("datoscuentasbancarias_lain.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);

            oos.writeObject(this.cuentas);

            oos.close();
            System.out.println("Cuentas guardadas correctamente en el fichero.");
        } catch (IOException e) {
            System.out.println("Error al guardar las cuentas: " + e.getMessage());
        }
    }

    /**
     * <EJERCICIO_2_PROG09>
     * Devuelve un conjunto con todos los IBAN de las cuentas del banco.
     * 
     * @return Set de cadenas con los IBAN.
     */
    public Set<String> listarIbans() {
        return cuentas.keySet();
    }

    /**
     * <EJERCICIO_2_PROG09>
     * Devuelve el nombre completo del titular de una cuenta según su IBAN.
     * 
     * @param iban IBAN de la cuenta.
     * @return Nombre completo del titular o null si no existe.
     */
    public String obtenerNombreTitular(String iban) {
        CuentaBancaria cuenta = cuentas.get(iban);
        if (cuenta == null) return null;

        return cuenta.getTitular().getNombre() + " " + cuenta.getTitular().getApellidos();
    }

    
    
}
