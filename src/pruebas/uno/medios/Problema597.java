package pruebas.uno.medios;

import java.util.Scanner;

public class Problema597 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int veces = sc.nextInt();

            for (int i = 0; i < veces; i++) {
                int personas = sc.nextInt();
                int expulsados = 0;
                int maximoVisto = -1;

                for (int j = 0; j < personas; j++) {
                    int actual = sc.nextInt();

                    if (actual < maximoVisto) {
                        expulsados++;
                    } else {
                        maximoVisto = actual;
                    }
                }
                System.out.println(expulsados);
            }
        }
    }
}
