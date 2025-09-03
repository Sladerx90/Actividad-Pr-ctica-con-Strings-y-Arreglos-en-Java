import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa una palabra: ");
        String palabra = entrada.nextLine();

        System.out.print("Ingresa la letra a contar: ");
        String letraAContar = entrada.nextLine();


        char letra = letraAContar.charAt(0);
        int contador = 0;


        for (int i = 0; i < palabra.length(); i++) {

            if (palabra.charAt(i) == letra) {
                contador++;
            }
        }

        System.out.println("La letra '" + letra + "' aparece " + contador + " veces en la palabra '" + palabra + "'.");

        entrada.close();
    }
}