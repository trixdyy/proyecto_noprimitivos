import java.util.HashMap;

public class Ejercicio3 {
    public static void main(String[] args) {
        HashMap<String, String> paises = new HashMap<>();
        paises.put("Colombia", "Bogotá");
        paises.put("Argentina", "Buenos Aires");
        paises.put("México", "Ciudad de México");

        System.out.println("La capital de Colombia es: " + paises.get("Colombia"));
    }
}
