package pruebas.uno.medios;

import java.util.Scanner;

public class Problema191 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int numAcuarios = sc.nextInt();
            
            for (int i = 0; i < numAcuarios; i++) {
                int c = sc.nextInt();
                int m = sc.nextInt(); 
                int d = sc.nextInt(); 
                
                int total = 0;
                
                for (int j = 0; j < c; j++) {
                    total += m;
                    m -= d;
                }
                
                System.out.println(total);
            }
        }
    }
}