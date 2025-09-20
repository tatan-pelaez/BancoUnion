package microservice.cuentas.auditoria;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditTransactionService {

    private final AuditTransactionRepository repository;

    public void registrarAuditoria(
            String metodo,
            String ruta,
            String request,
            String response,
            boolean exito,
            String error) {

        AuditTransaction audit = new AuditTransaction();
        audit.setMetodo(metodo);
        audit.setRuta(ruta);
        audit.setFechaHora(LocalDateTime.now());
        audit.setRequest(request);
        audit.setResponse(response);
        audit.setExito(exito);
        audit.setError(error);

        repository.save(audit);
    }
}