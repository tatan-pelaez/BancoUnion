package microservice.cuentas.core;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CoreClient {
    private final RestTemplate restTemplate;
    private final String coreServiceUrl;

    public CoreClient(RestTemplate restTemplate,
            @Value("${core.service.url}") String coreServiceUrl) {
        this.restTemplate = restTemplate;
        this.coreServiceUrl = coreServiceUrl;
    }

    public Core getCoreById(String id) {
        String url = coreServiceUrl + "/" + id;
        Core response = restTemplate.getForObject(url, Core.class);
        if (response == null) {
            throw new IllegalArgumentException("Cuenta no encontrada.");
        }
        return response;
    }

}
