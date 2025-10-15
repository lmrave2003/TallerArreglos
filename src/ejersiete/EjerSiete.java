package ejersiete;

import java.util.Scanner;

public class EjerSiete {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        int[] numeros = new int[10];
        int mayorSuma = -1;          // guarda la suma
        int posicionMayor = -1;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            int suma = sumaDigitos(numeros[i]);
            if (suma > mayorSuma) {
                mayorSuma = suma;
                posicionMayor = i;
            }
        }

        System.out.println("\nEl número con la mayor suma de digitos es: " + numeros[posicionMayor]);
        System.out.println("La suma de sus digitos es: " + mayorSuma);
        System.out.println("Está en la posicion: " + (posicionMayor + 1));
    }

    public static int sumaDigitos(int numero) {
        int suma = 0;
        numero = Math.abs(numero); // por si el número es negativo

        while (numero > 0) {
            suma += numero % 10;  // coge el último dígito
            numero /= 10;         // saca el último dígito
        }

        return suma;
    }
}
