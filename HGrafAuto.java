import java.util.Scanner;

public class HGrafAuto {

    final static int er = -1;

    // MATRIZ DE TRANSICION
    //      a   b   c
    final static int mt[][] = {
            {1, er, er}, // q0
            {er, 1, 2},  // q1
            {3, er, er}, // q2
            {er, 1, 2}   // q3
    };







    // OBTENER INDICE

    public static int getIndex(String letra) {

        if (letra.equals("a")) {
            return 0;
        }

        if (letra.equals("b")) {
            return 1;
        }

        if (letra.equals("c")) {
            return 2;
        }

        return -1;

    }








    public static void reto() {

        Scanner leer = new Scanner(System.in);

        System.out.println("Automata: ab+ca");
        System.out.print("Ingrese cadena: ");

        Scanner cadena = new Scanner(leer.nextLine()).useDelimiter(" ");

        int q = 0;
        int index;







        while (cadena.hasNext()) {

            index = getIndex(cadena.next());

            if (index == -1) {
                q = er;
                break;
            }

            q = mt[q][index];

            if (q == er) {
                break;
            }

        }








        // ESTADOS VALIDOS

        if (q == 1 || q == 3) {

            System.out.println("Cadena valida");

        } else {

            System.out.println("Cadena invalida");

        }

    }








    public static void main(String[] args) {

        reto();

    }

}