public class ASerieNum {

    public static void reto() {


        int lim = 9;


        // OPCIONAL

        /*
        import java.util.Scanner;
        Scanner leer = new Scanner(System.in);
        System.out.print("Ingrese el limite del patron: ");
        lim = leer.nextInt();
        */


        // VERSION FOR (SE EJECUTA)

        for (int i = 1; i <= lim; i++) {

            if (i % 2 != 0) {
                System.out.print(i + " ");
            } else {
                System.out.print("0 ");
            }

        }






        // VERSION WHILE

        /*
        int i = 1;

        while (i <= lim) {

            if (i % 2 != 0) {
                System.out.print(i + " ");
            } else {
                System.out.print("0 ");
            }

            i++;
        }
        */



        

        // VERSION DO WHILE

        /*
        int i = 1;

        do {

            if (i % 2 != 0) {
                System.out.print(i + " ");
            } else {
                System.out.print("0 ");
            }

            i++;

        } while (i <= lim);
        */

    }


    // PARA PROBAR SOLO ESTE EJERCICIO

    public static void main(String[] args) {

        reto();

    }

}