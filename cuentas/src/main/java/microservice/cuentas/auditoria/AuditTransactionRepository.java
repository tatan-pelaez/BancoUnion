package microservice.cuentas.auditoria;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuditTransactionRepository extends JpaRepository<AuditTransaction, String> {
}