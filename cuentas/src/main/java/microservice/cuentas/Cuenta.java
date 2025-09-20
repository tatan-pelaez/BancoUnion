package microservice.cuentas;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cuentas_inscritas", uniqueConstraints = @UniqueConstraint(columnNames = { "banco_id", "tipoCuenta",
        "numeroCuenta", "celular" }))
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cuenta {
    @Id
    private String idTx;

    @JoinColumn(nullable = false)
    @NotNull(message = "Es obligatorio")
    private String banco;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Es obligatorio")
    private TipoCuenta tipoCuenta;

    private String numeroCuenta;

    private String celular;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Es obligatorio")
    private TipoCanal canal;

    @Column(nullable = false)
    @NotNull(message = "Es obligatorio")
    private String alias;

    @Column(nullable = false)
    @NotNull(message = "Es obligatorio")
    private String tipoDocumentoTitular;

    @Column(nullable = false)
    @NotNull(message = "Es obligatorio")
    private String numeroDocumentoTitular;

    private int estado;
}