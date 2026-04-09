package pruebas.uno.dificiles;

import java.util.Scanner;

public class Problema332 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int numCasos = sc.nextInt();

            for (int k = 0; k < numCasos; k++) {
                long totalCombinado = 0;
                long[] s = new long[10];

                for (int i = 0; i < 10; i++) {
                    if (sc.hasNextLong()) {
                        s[i] = sc.nextLong();
                        totalCombinado += s[i];
                    }
                }

                long totalCinco = totalCombinado / 4;
                long c = totalCinco - s[0] - s[9];
                long a = s[1] - c;
                long b = s[0] - a;
                long e = s[8] - c;
                long d = s[9] - e;

                System.out.println(e + " " + d + " " + c + " " + b + " " + a);
            }
        }
    }
}