package ejemplos2025;

/**
 * Programa Fecha Aleatoria del año actual anterior a la fecha actual
 * @author diosdado
 */

import java.time.LocalDate;
import java.util.Scanner;

public class FechaAleatoria02 {
 
	public static void main(String[] args) {

            //----------------------------------------------
            //          Declaración de variables 
            //----------------------------------------------

            // Constantes


            // Variables de entrada




            // Variables de salida
            LocalDate fechaAleatoria = null;


            // Variables auxiliares


            // Clase Scanner para petición de datos de entrada
            Scanner teclado= new Scanner (System.in);
        
        
            //----------------------------------------------
            //                Entrada de datos 
            //----------------------------------------------
            System.out.println("FECHA ALEATORIA DEL AÑO ACTUAL ANTERIOR AL DÍA ACTUAL");
            System.out.println("-----------------------------------------------------");
            System.out.println(" ");


            //----------------------------------------------
            //                 Procesamiento 
            //----------------------------------------------
            LocalDate fechaActual = LocalDate.now();
            int yearActual = fechaActual.getYear();
            LocalDate fechaInicial = LocalDate.of (yearActual, 1, 1);
            int maxDias = fechaActual.getDayOfYear();
            int sumaDiasAleatorio = (int)(Math.random()*maxDias);
            fechaAleatoria = fechaInicial.plusDays(sumaDiasAleatorio);
            
            //---------------------------------------------
            //              Salida de resultados 
            //----------------------------------------------

            System.out.println ();
            System.out.println ("RESULTADO");
            System.out.println ("---------");
            System.out.println (fechaAleatoria);


            System.out.println ();
            System.out.println ("Fin del programa.");
        
        
	}
    
}