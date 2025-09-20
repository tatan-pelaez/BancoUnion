package microservice.cuentas.banco;

import lombok.Data;

@Data
public class BancoResponse {
    private Banco data;
    private String error;
}