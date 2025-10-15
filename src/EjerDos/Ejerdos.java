package ejerdos;

import java.util.Scanner;

public class EjerDos {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);
        int[] numeros = new int[10];
        int mayorPrimo = -1;
        int posicion = -1;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();

            if (esPrimo(numeros[i])) {

                if (numeros[i] > mayorPrimo) {
                    mayorPrimo = numeros[i];
                    posicion = i;
                }
            }
        }

        System.out.println("\nNumeros ingresados:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Posicion " + (i + 1) + ": " + numeros[i]);
        }

        if (mayorPrimo != -1) {
            System.out.println("\nEl mayor numero primo es: " + mayorPrimo);
            System.out.println("Esta en la posicion: " + (posicion + 1));
        } else {
            System.out.println("\nNo se ingresaron numeros primos.");
        }
    }

    public static boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
