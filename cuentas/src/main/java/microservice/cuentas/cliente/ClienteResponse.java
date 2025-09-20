package microservice.cuentas.cliente;

import lombok.Data;

@Data
public class ClienteResponse {
    private Cliente data;
    private String error;
}
