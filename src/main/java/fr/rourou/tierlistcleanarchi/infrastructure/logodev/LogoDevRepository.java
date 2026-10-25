package fr.rourou.tierlistcleanarchi.infrastructure.logodev;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Service
public class LogoDevRepository {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String apiKey;

    public LogoDevRepository(@Value("${logodev.api-key}") String apiKey) {
        this.apiKey = apiKey;
    }

    private HttpRequest getSearchLogoApiRequest(String domain) {
        return HttpRequest.newBuilder()
                .uri(URI.create("https://api.logo.dev/search?q=:" + domain))
                .header("Accept", "application/json")
                .header("Authorization", "Bearer " + apiKey)
                .GET()
                .build();
    }

    public List<LogoSearchResponseDTO> searchLogo(String domain) throws SearchErrorException {
        try {
            HttpRequest request = getSearchLogoApiRequest(domain);
            HttpClient httpClient = HttpClient.newHttpClient();
            HttpResponse<String> response = httpClient.send(request,
                    HttpResponse.BodyHandlers.ofString());
            return objectMapper.readValue(response.body(),
                    new TypeReference<List<LogoSearchResponseDTO>>() {
                    });
        } catch(IOException | InterruptedException e) {
            throw new SearchErrorException("Une exception est survenue.");
        }
    }
}
