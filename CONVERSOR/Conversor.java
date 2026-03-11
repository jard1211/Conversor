import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Conversor {

    public double convertir(String origen, String destino, double cantidad) {

        double tasa = obtenerTasa(origen, destino);

        return cantidad * tasa;
    }

    public double obtenerTasa(String origen, String destino) {

        String respuesta = ApiClient.obtenerDatos(origen);

        JsonObject json = JsonParser.parseString(respuesta).getAsJsonObject();

        JsonObject tasas = json.getAsJsonObject("conversion_rates");

        return tasas.get(destino).getAsDouble();
    }
}