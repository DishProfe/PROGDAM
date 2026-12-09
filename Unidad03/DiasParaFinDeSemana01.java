
package ejemplos2025;

/**
 * Programa Cálculo de cuántos días faltan para el fin de semana
 * @author diosdado
 */

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;


public class DiasParaFinDeSemana01 {
 
	public static void main(String[] args) {

            //----------------------------------------------
            //          Declaración de variables 
            //----------------------------------------------

            // Constantes


            // Variables de entrada




            // Variables de salida
            int numDiasParaFinSemana;


            // Variables auxiliares
            LocalDate fechaActual;
            DayOfWeek diaSemanaActual;
            int diaActual;

            // Clase Scanner para petición de datos de entrada
            Scanner teclado= new Scanner (System.in);
        
        
            //----------------------------------------------
            //                Entrada de datos 
            //----------------------------------------------
            System.out.println("CUÁNTOS DÍAS FALTAN PARA EL FIN DE SEMANA");
            System.out.println("-----------------------------------------");
            System.out.println(" ");


            //----------------------------------------------
            //                 Procesamiento 
            //----------------------------------------------
            fechaActual = LocalDate.now();
            diaSemanaActual = fechaActual.getDayOfWeek();
            
            switch (diaSemanaActual) {
                case DayOfWeek.MONDAY:
                    numDiasParaFinSemana = 5;
                    break;
                case DayOfWeek.TUESDAY:
                    numDiasParaFinSemana = 4;
                    break;
                case DayOfWeek.WEDNESDAY:
                    numDiasParaFinSemana = 3;
                    break;
                case DayOfWeek.THURSDAY:
                    numDiasParaFinSemana = 2;
                    break;
                case DayOfWeek.FRIDAY:
                    numDiasParaFinSemana = 1;
                    break;
                default:
                    numDiasParaFinSemana = 0;                                    
            }
            

            //---------------------------------------------
            //              Salida de resultados 
            //----------------------------------------------

            System.out.println ();
            System.out.println ("RESULTADO");
            System.out.println ("---------");
            System.out.println ("Faltan " + numDiasParaFinSemana + " para el fin de semana");

            System.out.println ();
            System.out.println ("Fin del programa.");
        
        
	}
    
}