package microservice.cuentas.core;

import lombok.Data;

@Data
public class CoreResponse {
    private Core data;
    private String error;
}
