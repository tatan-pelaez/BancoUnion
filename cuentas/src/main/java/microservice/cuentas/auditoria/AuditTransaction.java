package microservice.cuentas.auditoria;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit_transaction", schema = "AUDIT_TD")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuditTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idTx;

    @Column(nullable = false)
    private String metodo;

    @Column(nullable = false)
    private String ruta;

    @Column(nullable = false)
    private LocalDateTime fechaHora;

    @Lob
    private String request;

    @Lob
    private String response;

    @Column(nullable = false)
    private boolean exito;

    @Lob
    private String error;
}
