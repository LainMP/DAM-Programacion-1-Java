/*
 * Implementar un programa que muestre la tabla de multiplicar de un número 
 * leido desde teclado utilizando al menos tres bucles diferentes. 
 * El número leído desde teclado debe ser menor que 30. 
 * En caso contrario se mostrará un mensaje por pantalla y el programa finalizará.
 */

package lainm.prog04_ejerc1;
import java.util.Scanner;

/**
 * Clase principal que implementa un programa para mostrar la tabla de 
 * multiplicar de un número ingresado por teclado, utilizando tres tipos de bucles: 
 * for, while y do-while.
 * El número debe ser menor que 30, de lo contrario, el programa finaliza.
 * 
 * @author lainm
 */
public class PROG04_Ejerc1 {

    public static void main(String[] args) {
        
        System.out.print("Introduce un numero menor que 30: ");
        
        Scanner sc = new Scanner(System.in);
        
        int numero = sc.nextInt();
        
        // Verificar si el número es menor que 30
        if (numero <=30){
            
            // Imprimir tabla usando un bucle while
            System.out.println("TABLA DEL " + numero + " BUCLE WHILE");
            pintaTablaWhile(numero);
            
            
            // Imprimir tabla usando un bucle do-while
            System.out.println("TABLA DEL " + numero + " BUCLE DO-WHILE");
            pintaTablaWhile(numero);
            
            // Imprimir tabla usando un bucle for
            System.out.println("TABLA DEL " + numero + " BUCLE FOR");
            pintaTablaWhile(numero);
            
        } else {
            System.out.println("El numero no es menor que 30.");
        }
        
        
        
        
        
      sc.close();  
    }
   
    /**
     * Calcula el producto de dos números enteros.
     *
     * @param a Primer número.
     * @param b Segundo número.
     * @return El resultado de multiplicar a por b.
     */
    private static int multiplica(int a, int b){
                  
        return a*b;
    }
    
    
    /**
     * Imprime la tabla de multiplicar de un número utilizando un bucle while.
     *
     * @param numero Número del cual se generará la tabla de multiplicar.
     */
    
    private static void pintaTablaWhile(int numero){
        int i = 0;
        while (i<=10){
            System.out.println(i + "*" + numero + " = " + multiplica(numero, i));
            i++;
        }    
    }
    
    /**
     * Imprime la tabla de multiplicar de un número utilizando un bucle do-while.
     *
     * @param numero Número del cual se generará la tabla de multiplicar.
     */
    
    private static void pintaTablaDo (int numero){
        int i = 0;
        do{
            System.out.println(i + "*" + numero + " = " + multiplica(numero, i));
            i++;
          }while(i<=10);
    }
    
    /**
     * Imprime la tabla de multiplicar de un número utilizando un bucle for.
     *
     * @param numero Número del cual se generará la tabla de multiplicar.
     */
    private static void pintaTablaFor (int numero){
        for(int i = 0; i<=10; i++){
            System.out.println(i + "*" + numero + " = " + multiplica(numero, i));  
        }
        
    }
    
}
