package microservice.cuentas;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CuentaResponseDTO {
    private String banco;
    private TipoCuenta tipoCuenta;
    private String numeroCuenta;
    private String celular;
    private String nombreCuenta;
    private String tipoDocumentoTitular;
    private String numeroDocumentoTitular;
    private String permite;
}
