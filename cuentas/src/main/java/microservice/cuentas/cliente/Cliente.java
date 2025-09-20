package microservice.cuentas.cliente;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clientes")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    @Id
    @Column(nullable = false, unique = true)
    @NotBlank(message = "Es obligatorio")
    private String idTx;

    @Column(nullable = false)
    @NotBlank(message = "Es obligatorio")
    private String tipoDocumento;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Es obligatorio")
    private String numeroDocumento;

    @Column(nullable = false)
    @NotBlank(message = "Es obligatorio")
    private String primerNombre;

    private String segundoNombre;

    @Column(nullable = false)
    @NotBlank(message = "Es obligatorio")
    private String primerApellido;

    private String segundoApellido;

    @Column(nullable = false)
    @NotNull(message = "Es obligatorio")
    @Min(value = 1000000, message = "Teléfono debe tener al menos 7 dígitos")
    private Integer telefono;

    @Column(nullable = false)
    @NotBlank(message = "Es obligatorio")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$", message = "El correo debe tener un formato válido (ejemplo: usuario@dominio.com)")
    private String correElectronico;
}