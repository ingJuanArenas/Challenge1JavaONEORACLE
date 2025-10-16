package conversor.monedas;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import io.github.cdimascio.dotenv.Dotenv;

public class API_Exchange {
    Dotenv dotenv = Dotenv.load();
    String key = dotenv.get("API_KEY");
    String codigoOrigen;
    String url = "https://v6.exchangerate-api.com/v6/" + key + "/latest/";
    HttpClient cliente;
    HttpRequest solicitud;
    HttpResponse<String> respuesta;
    Gson gson;

    public API_Exchange() {
        cliente = HttpClient.newHttpClient();
        gson = new Gson();
    }

    public Moneda conversiones(String codigo) {
        Map<String, Double> valores = new HashMap<>();
        String url_moneda = url + codigo;
        solicitud = HttpRequest.newBuilder()
                .uri(URI.create(url_moneda))
                .GET()
                .build();
        try {
            respuesta = cliente.send(solicitud, HttpResponse.BodyHandlers.ofString());
            JsonElement jsonRespuesta = JsonParser.parseString(respuesta.body());
            JsonObject objectRespuesta = jsonRespuesta.getAsJsonObject();
            JsonObject tasasConversion = objectRespuesta.getAsJsonObject("conversion_rates");
            for (String moneda : tasasConversion.keySet()) {
                valores.put(moneda, tasasConversion.get(moneda).getAsDouble());
            }
        } catch (Exception e) {
            System.out.println("Error en la conversión o conexión");
        }

        Moneda base = new Moneda(codigo, valores);
        return base;
    }
}
