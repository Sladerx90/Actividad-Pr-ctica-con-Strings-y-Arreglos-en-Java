public class Ejercicio2 {
    public static void main(String[] args) {

        String rutCompleto = "12345678-9";

        String digitoVerificador = rutCompleto.substring(rutCompleto.length() - 1);


        System.out.println("El dígito verificador del RUT es: " + digitoVerificador);
    }
}
