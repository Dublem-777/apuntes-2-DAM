import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiService {
    private final HttpClient client;
    private final Gson gson;

    public ApiService() {
        this.client = HttpClient.newHttpClient();
        this.gson = new Gson();
    }

    public FounderInfo getFounderInfo(String houseName) throws Exception {
        String urlHouse = "https://www.anapioficeandfire.com/api/houses?name=" + houseName.replace(" ", "%20");
        HttpRequest reqHouse = HttpRequest.newBuilder().uri(URI.create(urlHouse)).build();
        HttpResponse<String> resHouse = client.send(reqHouse, HttpResponse.BodyHandlers.ofString());

        House[] houses = gson.fromJson(resHouse.body(), House[].class);

        if (houses != null && houses.length > 0) {
            House h = houses[0];
            String founderName = "Unknown";

            if (h.founder != null && !h.founder.isEmpty()) {
                try {
                    HttpRequest reqChar = HttpRequest.newBuilder().uri(URI.create(h.founder)).build();
                    HttpResponse<String> resChar = client.send(reqChar, HttpResponse.BodyHandlers.ofString());

                    Characters founder = gson.fromJson(resChar.body(), Characters.class);
                    if (founder.name != null) founderName = founder.name;
                } catch (Exception e) {
                    founderName = "Unknown";
                }
            }
            return new FounderInfo(h.name, founderName);
        } else {
            throw new Exception("No se encontró la casa introducida");
        }
    }
}