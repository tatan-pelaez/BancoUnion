package microservice.cuentas.banco;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bancos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Banco {
    @Id
    @Column(nullable = false, unique = true)
    private String idTx;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Es obligatorio")
    private String nombre;

    @NotNull
    private boolean ahorros;

    @NotNull
    private boolean corriente;

    @NotNull
    private boolean depositoelectronico;

    @NotNull
    private int longMax;

    @NotNull
    private int longMin;

    @Column(nullable = false)
    private boolean enabled = true;
}