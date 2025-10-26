
package prog08_ejer1;



import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

/**
 * Clase principal que gestiona la interacción con el usuario.
 * Contiene un menú para administrar cuentas bancarias.
 * 
 * @author lainm
 */
public class PROG08_Ejer1 {
    
    static Banco miBanco;
    static Scanner sc;
    
    /**
     * Método principal que inicia la ejecución del programa.
     * 
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        
        String codPais = "ES";
        String codBanco = "1234";
        String codSucursal = "4321";        
        
        sc = new Scanner(System.in);
        miBanco = new Banco(codPais, codBanco, codSucursal);
        
        // Carga las cuentas desde el fichero binario si existe (Ejercicio 1 - PROG09)
        miBanco.cargarCuentasDesdeFichero();

        
        int opcion;
        
        do{
            mostrarMenu();
            opcion = opcionMenu();
            switch(opcion){ 
                case 0 -> System.out.println("Salir.");
                case 1 -> cuentaNueva();
                case 2 -> lista();
                case 3 -> infoCuenta();
                case 4 -> realizarIngreso();
                case 5 -> retirarEfectivo();
                case 6 -> eliminarCuenta();
                case 7 -> generarListadoClientes();
                default -> System.out.println("Opcion invalida.");                    
            }           
        }while(opcion!=0);
        
        // Guarda las cuentas en un fichero binario al salir (Ejercicio 1 - PROG09)
        miBanco.guardarCuentasEnFichero();

        
        System.out.println("Cerrando el programa.");
        sc.close();
        
    }
    
    /**
     * Muestra el menú de opciones en consola.
     */
    public static void mostrarMenu(){
        System.out.println("-------------------");
        System.out.println("MENU BANCO");
        System.out.println("0 - Salir del programa.");
        System.out.println("1 - Abrir una Cuenta.");
        System.out.println("2 - Listar Cuentas Disponibles.");
        System.out.println("3 - Datos de una Cuenta.");
        System.out.println("4 - Realizar Ingreso.");
        System.out.println("5 - Retirar Efectivo.");
        System.out.println("6 - Eliminar Cuenta.");
        System.out.println("7 - Listado Clientes.");
    }
    
    /**
     * Solicita al usuario que seleccione una opción válida del menú.
     * 
     * @return Número de opción seleccionada.
     */
    public static int opcionMenu(){
        int opcion = -1;
        while(true){
            try{
                System.out.println("Seleccione una opcion");
                opcion = Integer.parseInt(sc.nextLine());
                if(opcion>=0 && opcion<=7){
                    return opcion;
                }else{
                    System.out.println("Introduce un numero entre 0 y 7.");
                }           
            }catch(NumberFormatException e){
                System.out.println("Escribe una opcion valida.");
            }
        }
    }
    
    /**
     * Permite la apertura de una nueva cuenta bancaria.
     */
    public static void cuentaNueva(){
        System.out.println("----------------------");
        System.out.println("APERTURA DE CUENTA");
        System.out.print("Nombre: ");
        String nombre=sc.nextLine();
        System.out.print("Apellidos: ");
        String apellidos=sc.nextLine();
        System.out.print("DNI: ");
        String dni=sc.nextLine();
        System.out.print("Saldo inicial: ");
        double saldo;
        while(true){
            try{
                saldo = Double.parseDouble(sc.nextLine());
                if(saldo>=0){
                    break;
                }else{
                    System.out.println("El saldo debe ser positivo");
                }                
            }catch(NumberFormatException e){
                System.out.println("Saldo invalido.");
            }
        }
        
        String tipo;
        while(true){
            System.out.print("Tipo de Cuenta ([A]horro,[P]ersonal,[E]mpresa): ");
            tipo = sc.nextLine();
            if(tipo.equalsIgnoreCase("A")|| tipo.equalsIgnoreCase("P")||tipo.equalsIgnoreCase("E")){
                break;
            }else{
                System.out.println("Tipo de cuenta invalido, seleccione: [A], [P] o [E]");
            }
        }
        boolean b=miBanco.abrirCuenta(tipo,nombre,apellidos,dni,saldo);
        
        if(b) System.out.println("Cuenta creada correctamente");
        else System.out.println("Cuenta no creada. Se ha alcanzado el límite.");
    }
    
    /**
     * Lista todas las cuentas disponibles en el banco.
     */
    public static void lista() {
    String cadena = miBanco.listadoCuentas();
    
    System.out.println(cadena != null ? cadena : "No hay cuentas creadas en el sistema.");
    }
    
    /**
     * Muestra la información de una cuenta en base a su IBAN.
     */
    public static void infoCuenta(){
        System.out.println("Introduce el IBAN: ");
        String iban = sc.nextLine();
        
        String cadena = miBanco.informacionCuenta(iban);
        System.out.println(cadena != null ? cadena : "No se ha encontrado cuenta con ese IBAN.");        
    }
    
    /**
     * Permite realizar un ingreso en una cuenta bancaria.
     */
    public static void realizarIngreso(){
        System.out.println("Introduce el IBAN: ");
        String iban = sc.nextLine();

        double cantidad;
        while(true){
            try{
                System.out.println("Introduce la cantidad a ingresar: ");
                cantidad = Double.parseDouble(sc.nextLine());
                if(cantidad>0){
                    break;
                }else{
                    System.out.println("La cantidad debe ser mayor que 0.");
                }
            }catch(NumberFormatException e){
                System.out.println("Cantidad inválida.");
            }    
        }

        if(miBanco.ingresoCuenta(iban, cantidad)){
            System.out.println("Ingreso realizado.");
        }else{
            System.out.println("No se ha podido realizar el ingreso. IBAN no válido.");
        }
    }

    
    /**
     * Permite realizar un retiro de efectivo en una cuenta bancaria.
     */
    public static void retirarEfectivo(){
        System.out.println("Introduce el IBAN: ");
        String iban = sc.nextLine();

        double cantidad;
        while(true){
            try{
                System.out.println("Introduce la cantidad a retirar: ");
                cantidad = Double.parseDouble(sc.nextLine());
                if(cantidad>0){
                    break;
                }else{
                    System.out.println("La cantidad debe ser mayor que 0.");
                }
            }catch(NumberFormatException e){
                System.out.println("Cantidad inválida.");
            }    
        }

        if(miBanco.retiradaCuenta(iban, cantidad)){
            System.out.println("Retiro de efectivo realizado.");
        }else{
            System.out.println("No se ha podido realizar el retiro. IBAN no válido o saldo insuficiente.");
        }
    }

    /**
     * Elimina una cuenta a partir del IBAN.
     */
    public static void eliminarCuenta(){
        System.out.println("Introduce el IBAN de la cuenta a eliminar:");
        String iban = sc.nextLine();

        if (miBanco.eliminarCuenta(iban)) {
            System.out.println("Cuenta eliminada correctamente.");
        } else {
            System.out.println("No se ha encontrado una cuenta con ese IBAN.");
        }
    }
    
    
    
    /**
     * <EJERCICIO_2_PROG09>
     * Genera un fichero de texto con el listado de clientes del banco.
     * Cada línea contiene el nombre del titular y el IBAN de la cuenta.
     * Al final del fichero se indica el número total de cuentas.
     */
    public static void generarListadoClientes() {
        try {
            FileWriter fw = new FileWriter("ListadoClientes_lain.txt");
            BufferedWriter bw = new BufferedWriter(fw);

            int contador = 0;
            for (String iban : miBanco.listarIbans()) {
                String nombre = miBanco.obtenerNombreTitular(iban);
                bw.write(nombre + " - " + iban);
                bw.newLine();
                contador++;
            }

            bw.write("Total cuentas: " + contador);
            bw.close();
            System.out.println("Listado generado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al generar el listado: " + e.getMessage());
        }
    }


}
