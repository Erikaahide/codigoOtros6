
//Genera 20 números aleatorios entre 20 y 400.
//Muestra todos los números en una línea.

//import de java.util
import java.util.Scanner;

//corregir nombre clase
public class Codigo6 {

	// agregar metodo main
	public static void main(String[] args) {
		// agregar palabra new
		int[] n = new int[20];
		//inicializar el scanner
		Scanner scanner = new Scanner(System.in);
	
		//agregar un mas para que sea uncremental
	    for (int i = 0; i < 20; i++) {
	      n[i] = (int)(Math.random() * 381) + 20;
	      System.out.print(n[i] + " ");
		  //syso
	    }
	    
		//syso.println
	    System.out.println("\n¿Qué números quiere resaltar? ");
	    System.out.print("(1 – los múltiplos de 5, 2 – los múltiplos de 7): ");
	    //uso de scanner
		int opcion = scanner.nextInt();

		//validar entrada 1 o 2
		while (opcion != 1 && opcion != 2) {
			System.out.print("Opción no válida. Intente de nuevo (1 o 2): ");
			opcion = scanner.nextInt();
		}
		
		//orden correcto del ternario
	    int multiplo = (opcion == 1) ? 5 : 7;

		//char a int, foreach a for
	    for (int e : n) {
	      if (e % multiplo == 0) {
	        System.out.print("[" + e + "] ");
		  }else {
	        System.out.print(e + " ");
			//syso
	      }
		  
	    }
		// cerrar scanner dentro de main
		scanner.close();
	}//main
}//class
