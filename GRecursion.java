public class GRecursion {

    // METODO RECURSIVO

    public static int suma(int a, int b) {

        // CASO BASE
        if (b == 0) {
            return a;
        }

        // CASO RECURSIVO
        return suma(a + 1, b - 1);

    }

    public static void reto() {

        int a = 5;
        int b = 3;



        // VERSION FOR (SE EJECUTA)

        for (int i = 1; i <= 1; i++) {

            int resultado = suma(a, b);

            System.out.println("La suma es: " + resultado);

        }










        // VERSION WHILE

        /*
        int i = 1;

        while (i <= 1) {

            int resultado = suma(a, b);

            System.out.println("La suma es: " + resultado);

            i++;
        }
        */










        // VERSION DO WHILE

        /*
        int i = 1;

        do {

            int resultado = suma(a, b);

            System.out.println("La suma es: " + resultado);

            i++;

        } while (i <= 1);
        */

    }










    // PARA PROBAR SOLO ESTE EJERCICIO

    public static void main(String[] args) {

        reto();

    }
}