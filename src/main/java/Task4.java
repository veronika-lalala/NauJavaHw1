import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


public class Task4
{
    public static void main(String[] args) throws IOException, InterruptedException
    {
        try (HttpClient httpClient=HttpClient.newHttpClient()){
            HttpRequest request=HttpRequest.newBuilder()
                    .uri(URI.create("https://httpbin.org/anything"))
                    .header("Accept", "application/json,text/html,application/xhtml+xml")
                    .build();
            HttpResponse response= httpClient.send(request,HttpResponse.BodyHandlers.ofString());
            ObjectMapper objectMapper=new ObjectMapper();
            JsonNode node=objectMapper.readTree(response.body().toString());
            System.out.println(node.at("/headers/Accept").asText());
        }
    }
}
