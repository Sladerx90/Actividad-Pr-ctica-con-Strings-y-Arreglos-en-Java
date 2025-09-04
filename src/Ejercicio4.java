public class Ejercicio4 {
    public static void main(String[] args) {
        int[] numeros = {15, 8, 25, 4, 30, 12};

        int max = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
        }

        System.out.println("El número mayor en el arreglo es: " + max);
    }
}

