import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ApiClient {

    private static final String API_KEY = "3fd9f956ae0d9ecf5aed9cbb";

    public static String obtenerDatos(String monedaBase) {
        try {

            String direccion = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/" + monedaBase;

            URL url = new URL(direccion);

            HttpURLConnection conexion = (HttpURLConnection) url.openConnection();
            conexion.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conexion.getInputStream()));

            String linea;
            StringBuilder respuesta = new StringBuilder();

            while ((linea = reader.readLine()) != null) {
                respuesta.append(linea);
            }

            reader.close();

            return respuesta.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}