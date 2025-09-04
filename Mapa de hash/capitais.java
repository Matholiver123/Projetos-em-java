import java.util.HashMap;

public class capitais {
    public static void main(String[] args) {
        HashMap<String, String> capitalCities = new HashMap<>();

        capitalCities.put("Brasil", "Brasília");
        capitalCities.put("Argentina", "Buenos Aires");
        capitalCities.put("França", "Paris");
        capitalCities.put("Japão", "Tóquio");
        capitalCities.put("EUA", "Washington DC");

        capitalCities.put("Brasil", "Rio de Janeiro");

        System.out.println("Capitais:");
        System.out.println(capitalCities);
    }
}
