package  ejercinco;

import java.util.Scanner;

public class EjerCinco {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] numeros = new int[10];
        int mayor = Integer.MIN_VALUE; // esto es para el valor mas pequeño posible
        int repeticiones = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        for (int i = 0; i < 10; i++) { // esto es para ver cuantas veces se repite el mayor
            if (numeros[i] == mayor) {
                repeticiones++;
            }
        }

        System.out.println("\nEl numero mayor es: " + mayor);
        System.out.println("Se repite " + repeticiones + " vez/veces.");
    }
}
