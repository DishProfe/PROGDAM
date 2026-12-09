
package ejemplos2025;

/**
 * Programa Números aleatorios
 * @author diosdado
 */

import java.util.Scanner;


public class Aleatorios08 {
 
	public static void main(String[] args) {

            //----------------------------------------------
            //          Declaración de variables 
            //----------------------------------------------

            // Constantes
            final int NUM_CARAS = 6;
            

            // Variables de entrada
            int cantidadLanzamientos;



            // Variables de salida
            int resultadoDado;



            // Variables auxiliares

            // Clase Scanner para petición de datos de entrada
            Scanner teclado= new Scanner (System.in);
        
        
            //----------------------------------------------
            //                Entrada de datos 
            //----------------------------------------------
            System.out.println("TIRADA DE DADO TRUCADO");
            System.out.println("-----------------------");
            System.out.println("La probabilidad de que salga 1 es del 50%");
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
            System.out.println ("Lanzamos un dado " + cantidadLanzamientos + " veces: ");
            for ( int contador = 1 ; contador <= cantidadLanzamientos ; contador++  ) {

                double aleatorio = Math.random();
                resultadoDado = aleatorio < 0.5 ? 1 : (int)(aleatorio*10)-3;

                System.out.print (resultadoDado + " ");
            }            
            
            



            System.out.println ();
            System.out.println ("Fin del programa.");
        
        
	}
    
}