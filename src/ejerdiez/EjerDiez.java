package ejerdiez;

import java.util.Scanner;

public class EjerDiez {

    public static void main(String[] args) {

        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de estudiantes (máximo 50): ");
        int N = leer.nextInt();

        if (N > 50 || N <= 0) {
            System.out.println("el numero de estudiantes debe estar entre 1 y 50.");
            return;
        }

        int[] cedula = new int[N];  // Arreglos para almacenar los datos
        int[] sexo = new int[N];
        int[] trabaja = new int[N];
        int[] sueldo = new int[N];

        int hombres = 0, mujeres = 0;
        int hombresTrabajan = 0, mujeresTrabajan = 0;
        int totalSueldoHombres = 0, totalSueldoMujeres = 0;

        for (int i = 0; i < N; i++) {
            System.out.println("\nEstudiante numero" + (i + 1));

            System.out.print("Ingrese la cédula: ");
            cedula[i] = leer.nextInt();

            System.out.print("Ingrese el sexo (1 - Masculino, 2 - Femenino): ");
            sexo[i] = leer.nextInt();

            System.out.print("Trabaja? (1 - Sí, 2 - No): ");
            trabaja[i] = leer.nextInt();

            if (trabaja[i] == 1) {
                System.out.print("Ingrese el sueldo: ");
                sueldo[i] = leer.nextInt();
            } else {
                sueldo[i] = 0;
            }

            if (sexo[i] == 1) {
                hombres++;
                if (trabaja[i] == 1) {
                    hombresTrabajan++;
                    totalSueldoHombres += sueldo[i];
                }
            } else if (sexo[i] == 2) {
                mujeres++;
                if (trabaja[i] == 1) {
                    mujeresTrabajan++;
                    totalSueldoMujeres += sueldo[i];
                }
            }
        }

        // --- Cálculos ---
        double porcHombres = (hombres * 100.0) / N;
        double porcMujeres = (mujeres * 100.0) / N;

        double porcHombresTrabajan = (hombresTrabajan * 100.0) / N;
        double porcMujeresTrabajan = (mujeresTrabajan * 100.0) / N;

        double promedioHombres = (hombresTrabajan > 0) ? (totalSueldoHombres / (double) hombresTrabajan) : 0;
        double promedioMujeres = (mujeresTrabajan > 0) ? (totalSueldoMujeres / (double) mujeresTrabajan) : 0;

        // --- Resultados ---
        System.out.println("\nresultados");
        System.out.printf("Porcentaje de hombres: \n", porcHombres);
        System.out.printf("Porcentaje de mujeres: \n", porcMujeres);
        System.out.printf("Porcentaje de hombres que trabajan: \n", porcHombresTrabajan);
        System.out.printf("Porcentaje de mujeres que trabajan: \n", porcMujeresTrabajan);
        System.out.printf("Sueldo promedio de hombres que trabajan: \n", promedioHombres);
        System.out.printf("Sueldo promedio de mujeres que trabajan: \n", promedioMujeres);
    }
}
