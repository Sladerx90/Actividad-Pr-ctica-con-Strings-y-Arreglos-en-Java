import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa una palabra: ");
        String palabra = scanner.nextLine(); // 4. Leer la palabra
        System.out.println("ingrese una letra");
        String letras = scanner.nextLine();
        int contadorDeLetras = 0; // 5. Inicializar el contador

        // 6. Iterar sobre la palabra
        for (int i = 0; i < palabra.length(); i++) {
            char letra = palabra.charAt(i); // 7. Obtener el carácter

            // 7. Verificar si es una letra y 8. Incrementar el contador
            if (Character.isLetter(letra)) {
                contadorDeLetras++;
            }
        }

        // 9. Mostrar el resultado
        System.out.println("La palabra tiene " + contadorDeLetras + " letras.");

        scanner.close(); // Cerrar el Scanner para liberar recursos
    }
}