import java.util.Scanner;

public class EArrays {

    public static void reto() {

        Scanner leer = new Scanner(System.in);

        int tam;
        char car;

        System.out.print("Ingrese el tamaño: ");
        tam = leer.nextInt();

        System.out.print("Ingrese el caracter: ");
        car = leer.next().charAt(0);


        // VERSION FOR (SE EJECUTA)

        // LETRA A

        System.out.println("\nLETRA A:\n");

        for (int i = 0; i < tam; i++) {

            for (int j = 0; j < tam; j++) {

                if (j == 0 || j == tam - 1 || i == 0 || i == tam / 2) {
                    System.out.print(car + " ");
                } else {
                    System.out.print("  ");
                }

            }

            System.out.println();
        }


        // LETRA N

        System.out.println("\nLETRA N:\n");

        for (int i = 0; i < tam; i++) {

            for (int j = 0; j < tam; j++) {

                if (j == 0 || j == tam - 1 || i == j) {
                    System.out.print(car + " ");
                } else {
                    System.out.print("  ");
                }

            }

            System.out.println();
        }







        // VERSION WHILE

        /*
        int i = 0;

        while (i < tam) {

            int j = 0;

            while (j < tam) {

                if (j == 0 || j == tam - 1 || i == 0 || i == tam / 2) {
                    System.out.print(car + " ");
                } else {
                    System.out.print("  ");
                }

                j++;
            }

            System.out.println();

            i++;
        }
        */








  // VERSION DO WHILE

/*
int i = 0;

do {

    int j = 0;

    do {

        if (j == 0 || j == tam - 1 || i == 0 || i == tam / 2) {
            System.out.print(car + " ");
        } else {
            System.out.print("  ");
        }

        j++;

    } while (j < tam);

    System.out.println();

    i++;

} while (i < tam);
*/

    }


    public static void main(String[] args) {

        reto();

    }

}