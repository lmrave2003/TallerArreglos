package ejerseis;

import java.util.Scanner;

public class EjerSeis {


        public static void main(String[] args) {
            Scanner leer = new Scanner(System.in);
            int[] numeros = new int[10];
            int suma = 0;

            System.out.println("Ingrese 10 numeros enteros:");
            for (int i = 0; i < 10; i++) {
                System.out.print("Numero " + (i + 1) + ": ");
                numeros[i] = leer.nextInt();
                suma += numeros[i];
            }

            int promedio = suma / 10;

            boolean encontrado = false; //para el promedio
            for (int i = 0; i < 10; i++) {
                if (numeros[i] == promedio) {
                    encontrado = true;
                    break;
                }
            }

            // Mostrar resultados
            System.out.println("\nEl promedio entero de los numeros es: " + promedio);

            if (encontrado) {
                System.out.println("El promedio si esta en el arreglo.");
            } else {
                System.out.println("El promedio no esta en el arreglo.");
            }

            System.out.println("\nLos numeros ingresados fueron:");
            for (int i = 0; i < 10; i++) {
                System.out.println("Posicion " + (i + 1) + ": " + numeros[i]);
            }

            leer.close();
        }
    }
