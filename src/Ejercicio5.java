import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

                Scanner scanner = new Scanner(System.in);

                System.out.print("Ingresa una palabra: ");
                String palabraOriginal = scanner.nextLine();

                String palabraInvertida = "";

                for (int i = palabraOriginal.length() - 1; i >= 0; i--) {
                    palabraInvertida += palabraOriginal.charAt(i);
                }

                System.out.println("La palabra invertida es: " + palabraInvertida);

                scanner.close();
            }
        }