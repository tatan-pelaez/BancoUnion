package microservice.cuentas.banco;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BancoClient {

    private final RestTemplate restTemplate;
    private final String bancoServiceUrl;

    public BancoClient(RestTemplate restTemplate,
            @Value("${banco.service.url}") String bancoServiceUrl) {
        this.restTemplate = restTemplate;
        this.bancoServiceUrl = bancoServiceUrl;
    }

    public Banco getBancoById(String id) {
        String url = bancoServiceUrl + "/" + id;
        BancoResponse response = restTemplate.getForObject(url, BancoResponse.class);

        if (response == null || response.getError() != null) {
            throw new IllegalArgumentException(response != null ? response.getError() : "Banco no encontrado");
        }

        return response.getData();
    }

}