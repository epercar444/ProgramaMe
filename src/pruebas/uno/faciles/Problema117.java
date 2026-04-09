package pruebas.uno.faciles;

import java.util.Scanner;

public class Problema117 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int numCasos = sc.nextInt();
            for (int i = 0; i < numCasos; i++) {
                String textoSoy = sc.next();
                String textoNombre = sc.next();
                System.out.println("Hola, "+textoNombre+".");
            }
	}
	}
}