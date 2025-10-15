package ejercuatro;

import java.util.Scanner;

public class EjerCuatro {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }
        System.out.println("\nLos numeros que terminan en 4 estan en las posiciones:");

        boolean encontrado = false;
        for (int i = 0; i < 10; i++) {
            if (numeros[i] % 10 == 4 || numeros[i] % 10 == -4) { // para ver si metieron negativos
                System.out.println("Posicion " + (i + 1) + ": " + numeros[i]);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Ningun numero termina en 4.");
        }

        leer.close();
    }
}
