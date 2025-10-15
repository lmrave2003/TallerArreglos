package ejerttres;

public class EjerTTres {

    public static void main(String[] args) {
        int[] numeros = new int[10];
        int contador = 0;
        int numero = 100;


        while (contador < 10 && numero <= 300) {
            if (esPrimo(numero)) {
                numeros[contador] = numero;
                contador++;
            }
            numero++;
        }

        System.out.println("Los 10 numeros primos entre 100 y 300 son:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Posicion " + (i + 1) + ": " + numeros[i]);
        }
    }
    public static boolean esPrimo(int n) {
        if (n < 2) return false;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}