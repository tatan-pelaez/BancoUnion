package microservice.cuentas.auditoria;

import java.util.Comparator;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auditoria")
public class AuditTransactionController {
    private final AuditTransactionRepository auditRepository;

    public AuditTransactionController(AuditTransactionRepository auditRepository) {
        this.auditRepository = auditRepository;
    }

    @GetMapping
    public ResponseEntity<List<AuditTransaction>> consultarAuditoria(
            @RequestParam(required = false) Boolean exito,
            @RequestParam(required = false) String metodo,
            @RequestParam(required = false) String ruta) {

        List<AuditTransaction> lista = auditRepository.findAll().stream()
                .filter(a -> exito == null || a.isExito() == exito)
                .filter(a -> metodo == null || a.getMetodo().equalsIgnoreCase(metodo))
                .filter(a -> ruta == null || a.getRuta().equalsIgnoreCase(ruta))
                .sorted(Comparator.comparing(AuditTransaction::getFechaHora).reversed())
                .toList();

        return ResponseEntity.ok(lista);
    }
}
