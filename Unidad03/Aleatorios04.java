
package ejemplos2025;

/**
 * Programa Números aleatorios
 * @author diosdado
 */

import java.util.Scanner;


public class Aleatorios04 {
 
	public static void main(String[] args) {

            //----------------------------------------------
            //          Declaración de variables 
            //----------------------------------------------

            // Constantes


            // Variables de entrada
            int cantidadLanzamientos;



            // Variables de salida
            String resultado;



            // Variables auxiliares

            // Clase Scanner para petición de datos de entrada
            Scanner teclado= new Scanner (System.in);
        
        
            //----------------------------------------------
            //                Entrada de datos 
            //----------------------------------------------
            System.out.println("CARA O CRUZ");
            System.out.println("------------------");
            System.out.println ("Introduzca número de lanzamientos:");
            cantidadLanzamientos = teclado.nextInt();
            

            //----------------------------------------------
            //                 Procesamiento 
            //                      +
            //              Salida de resultados 
            //----------------------------------------------

            
            System.out.println ();
            System.out.println ("RESULTADO");
            System.out.println ("---------");
            System.out.println ("Lanzamos una moneda " + cantidadLanzamientos + " veces: ");
            for ( int contador = 1 ; contador <= cantidadLanzamientos ; contador++  ) {
                resultado = Math.random() < 0.5 ? "CARA" : "CRUZ";
                System.out.print (resultado + " ");
            }            
            
            



            System.out.println ();
            System.out.println ("Fin del programa.");
        
        
	}
    
}