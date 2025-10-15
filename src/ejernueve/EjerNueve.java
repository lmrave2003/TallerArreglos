package ejernueve;

import java.util.Scanner;

public class EjerNueve {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        System.out.println("\nNumeros comprendidos entre 1 y cada numero ingresado");

        for (int i = 0; i < 10; i++) {  // Mostrar los números
            System.out.print("Entre 1 y " + numeros[i] + ": ");

            for (int j = 1; j <= numeros[i]; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        leer.close();
    }
}
