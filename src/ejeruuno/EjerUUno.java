package ejeruuno;

import java.util.Scanner;

public class EjerUUno {


    //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        int[] numeros = new int[10];
        Scanner leer = new Scanner(System.in);
        int elMayor = -1;
        int suPosicion = -1;

        for (int i = 0; i < 10; i++) {
            System.out.print("Ponga el numero " + (i + 1) + ": ");

            numeros[i] = leer.nextInt();
            if (numeros[i] > elMayor) {

                elMayor = numeros[i];
                suPosicion = i;
            }
        }
        System.out.println("El numero mayor es: " + elMayor);
        System.out.println("esta en la posicion5+ " + suPosicion + ".");
    }
}