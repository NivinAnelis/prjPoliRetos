public class BSerieChar {

    public static void reto() {

        int lim = 7;

        
        // OPCIONAL

        /*
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese el limite del patron: ");
        lim = leer.nextInt();
        */


        // VERSION FOR (SE EJECUTA)

        int a = 1;
        int b = 1;

        for (int i = 1; i <= lim; i++) {

            for (int j = 1; j <= a; j++) {
                System.out.print("+");
            }

            System.out.print(" ");

            int siguiente = a + b;
            a = b;
            b = siguiente;
        }

        

        
        // VERSION WHILE

        /*
        int a = 1;
        int b = 1;
        int i = 1;

        while (i <= lim) {

            int j = 1;

            while (j <= a) {
                System.out.print("+");
                j++;
            }

            System.out.print(" ");

            int siguiente = a + b;
            a = b;
            b = siguiente;

            i++;
        }
        */

      


        // VERSION DO WHILE

        /*
        int a = 1;
        int b = 1;
        int i = 1;

        do {

            int j = 1;

            do {
                System.out.print("+");
                j++;
            } while (j <= a);

            System.out.print(" ");

            int siguiente = a + b;
            a = b;
            b = siguiente;

            i++;

        } while (i <= lim);
        */

    }


    public static void main(String[] args) {

        reto();

    }

}