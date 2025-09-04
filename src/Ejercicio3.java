public class Ejercicio3 {
    public static void main(String[] args) {

                int[] original = {1, 2, 3, 4, 5};

                int[] invertido = new int[original.length];

                for (int i = 0; i < original.length; i++) {
                    invertido[i] = original[original.length - 1 - i];
                }

                System.out.println("Arreglo original:");
                for (int valor : original) {
                    System.out.print(valor + " ");
                }

                System.out.println("\nArreglo invertido:");
                for (int valor : invertido) {
                    System.out.print(valor + " ");
                }
            }
        }
