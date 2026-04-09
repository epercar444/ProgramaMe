package pruebas.uno.faciles;

import java.util.Scanner;

public class Problema595 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int numPruebas = sc.nextInt();
            for (int i = 0; i < numPruebas; i++) {
                if (sc.hasNextInt()) {
                    int idProblema = sc.nextInt();
                    int volumen = idProblema / 100;
                    System.out.println(volumen);
                }
            }
        }
        sc.close();
    }
}

