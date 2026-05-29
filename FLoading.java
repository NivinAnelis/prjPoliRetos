import java.util.Scanner;

public class FLoading {

    public static void reto() {

        Scanner leer = new Scanner(System.in);

        char car;

        System.out.print("Ingrese un caracter: ");
        car = leer.next().charAt(0);

        int total = 20;


        // VERSION FOR (SE EJECUTA)

        for (int avance = 1; avance <= total; avance++) {

            int porcentaje = avance * 100 / total;

            System.out.print("\r[");

            for (int i = 1; i <= avance; i++) {
                System.out.print(car);
            }

            for (int i = avance + 1; i <= total; i++) {
                System.out.print(" ");
            }

            System.out.print("] " + porcentaje + "%");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }

        }

        System.out.println();






        // VERSION WHILE

        /*
        int avance = 1;

        while (avance <= total) {

            int porcentaje = avance * 100 / total;

            System.out.print("\r[");

            int i = 1;

            while (i <= avance) {
                System.out.print(car);
                i++;
            }

            while (i <= total) {
                System.out.print(" ");
                i++;
            }

            System.out.print("] " + porcentaje + "%");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }

            avance++;
        }

        System.out.println();
        */








        // VERSION DO WHILE

        /*
        int avance = 1;

        do {

            int porcentaje = avance * 100 / total;

            System.out.print("\r[");

            int i = 1;

            do {
                System.out.print(car);
                i++;
            } while (i <= avance);

            while (i <= total) {
                System.out.print(" ");
                i++;
            }

            System.out.print("] " + porcentaje + "%");

            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }

            avance++;

        } while (avance <= total);

        System.out.println();
        */

    }


    public static void main(String[] args) {

        reto();

    }

}