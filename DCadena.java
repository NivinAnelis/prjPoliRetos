import java.util.Scanner;

public class DCadena {

    public static void reto() {

        Scanner leer = new Scanner(System.in);

        String frase;
        int cont = 0;

        System.out.print("Ingrese una frase: ");
        frase = leer.nextLine();

        frase = frase.toLowerCase();


        // VERSION FOR (SE EJECUTA)

        for (int i = 0; i < frase.length(); i++) {

            char letra = frase.charAt(i);

            if (letra >= 'a' && letra <= 'z') {

                if (letra != 'a' && letra != 'e' && letra != 'i' && letra != 'o' && letra != 'u') {
                    cont++;
                }

            }

        }


        // VERSION WHILE

        /*
        int i = 0;

        while (i < frase.length()) {

            char letra = frase.charAt(i);

            if (letra >= 'a' && letra <= 'z') {

                if (letra != 'a' && letra != 'e' && letra != 'i' && letra != 'o' && letra != 'u') {
                    cont++;
                }

            }

            i++;
        }
        */


        // VERSION DO WHILE

        /*
        int i = 0;

        do {

            char letra = frase.charAt(i);

            if (letra >= 'a' && letra <= 'z') {

                if (letra != 'a' && letra != 'e' && letra != 'i' && letra != 'o' && letra != 'u') {
                    cont++;
                }

            }

            i++;

        } while (i < frase.length());
        */


        System.out.println("Tiene " + cont + " consonantes");

    }


    public static void main(String[] args) {

        reto();

    }

}