package microservice.cuentas.core;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "core")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Core {
    @Id
    @Column(nullable = false, unique = true)
    private String idTx;

    private String numeroCuenta;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Es obligatorio")
    private EstadoCuenta estado;

    @NotNull
    private boolean propia;
}