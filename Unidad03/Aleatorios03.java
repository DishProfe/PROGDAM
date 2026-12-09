
package ejemplos2025;

/**
 * Programa Números aleatorios
 * @author diosdado
 */

import java.util.Scanner;


public class Aleatorios03 {
 
	public static void main(String[] args) {

            //----------------------------------------------
            //          Declaración de variables 
            //----------------------------------------------

            // Constantes


            // Variables de entrada
            int valInicial;
            int valFinal;
            int cantidadNumeros;



            // Variables de salida
            double numeroAleatorio;



            // Variables auxiliares

            // Clase Scanner para petición de datos de entrada
            Scanner teclado= new Scanner (System.in);
        
        
            //----------------------------------------------
            //                Entrada de datos 
            //----------------------------------------------
            System.out.println("NÚMEROS ALEATORIOS");
            System.out.println("------------------");
            System.out.println ("Introduzca valor inicial, valor final y cantidad de números aleatorios a generar:");
            valInicial = teclado.nextInt();
            valFinal = teclado.nextInt();
            cantidadNumeros = teclado.nextInt();
            

            //----------------------------------------------
            //                 Procesamiento 
            //                      +
            //              Salida de resultados 
            //----------------------------------------------

            
            System.out.println ();
            System.out.println ("RESULTADO");
            System.out.println ("---------");
            int anchura = valFinal - valInicial + 1;
            System.out.println ("Aleatorios int entre " + 
                    valInicial + " y " + valFinal + ": ");
            for ( int contador = 1 ; contador <= cantidadNumeros ; contador++  ) {
                numeroAleatorio = valInicial + (anchura * Math.random());
                System.out.println (numeroAleatorio);
            }            
            
            



            System.out.println ();
            System.out.println ("Fin del programa.");
        
        
	}
    
}