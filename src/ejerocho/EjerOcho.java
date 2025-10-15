package ejerocho;

import java.util.Scanner;

public class EjerOcho {

    public static void main(String[] args) {
        Scanner leer = new Scanner(System.in);

        int[] numeros = new int[10];
        long[] factoriales = new long[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = leer.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            factoriales[i] = calcularFactorial(numeros[i]); //para calcular el factorial
        }

        System.out.println("\nNumeros y sus factoriales:");
        for (int i = 0; i < 10; i++) {
            System.out.println("Numero: " + numeros[i] + " : " + factoriales[i]);
        }

        leer.close();
    }


    public static long calcularFactorial(int n) {
        if (n < 0) {
            return -1; // para no sacar el factorial de numeros negavtivos
        }

        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        return factorial;
    }
}
