public class Ejercicio1 {
    public static void main(String[] args) {
        double[] notas = {3.5, 4.8, 2.9, 5.0, 4.1};
        double mayor = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > mayor) {
                mayor = notas[i];
            }
        }

        System.out.println("La nota más alta es: " + mayor);
    }
}
