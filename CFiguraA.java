public class CFiguraA {

    public static void reto() {

        int tam = 5;


        // OPCIONAL

        /*
        Scanner leer = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la figura: ");
        tam = leer.nextInt();
        */


        // VERSION FOR (SE EJECUTA)

        for (int i = 1; i <= tam; i++) {

            for (int j = 1; j <= tam; j++) {

                if (i == 1 || i == tam) {

                    if (j % 2 != 0) {
                        System.out.print("* ");
                    } else {
                        System.out.print("+ ");
                    }

                } else if (j == 1 || j == tam) {

                    if (i % 2 != 0) {
                        System.out.print("* ");
                    } else {
                        System.out.print("+ ");
                    }

                } else {

                    System.out.print("  ");

                }

            }

            System.out.println();
        }







        // VERSION WHILE

        /*
        int i = 1;

        while (i <= tam) {

            int j = 1;

            while (j <= tam) {

                if (i == 1 || i == tam) {

                    if (j % 2 != 0) {
                        System.out.print("* ");
                    } else {
                        System.out.print("+ ");
                    }

                } else if (j == 1 || j == tam) {

                    if (i % 2 != 0) {
                        System.out.print("* ");
                    } else {
                        System.out.print("+ ");
                    }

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
        int i = 1;

        do {

            int j = 1;

            do {

                if (i == 1 || i == tam) {

                    if (j % 2 != 0) {
                        System.out.print("* ");
                    } else {
                        System.out.print("+ ");
                    }

                } else if (j == 1 || j == tam) {

                    if (i % 2 != 0) {
                        System.out.print("* ");
                    } else {
                        System.out.print("+ ");
                    }

                } else {

                    System.out.print("  ");

                }

                j++;

            } while (j <= tam);

            System.out.println();

            i++;

        } while (i <= tam);
        */

    }


    public static void main(String[] args) {

        reto();

    }

}