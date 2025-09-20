package microservice.cuentas.cliente;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import microservice.cuentas.banco.BancoResponse;

@Component
public class ClienteClient {

    private final RestTemplate restTemplate;
    private final String clienteServiceUrl;

    public ClienteClient(RestTemplate restTemplate,
            @Value("${cliente.service.url}") String clienteServiceUrl) {
        this.restTemplate = restTemplate;
        this.clienteServiceUrl = clienteServiceUrl;
    }

    public Cliente getClienteById(String tipo, String numero) {
        String url = clienteServiceUrl + "/" + tipo + "_" + numero;
        ClienteResponse response = restTemplate.getForObject(url, ClienteResponse.class);

        if (response == null || response.getError() != null) {
            throw new IllegalArgumentException(response != null ? response.getError() : "Cliente no encontrado");
        }

        return response.getData();
    }
}
