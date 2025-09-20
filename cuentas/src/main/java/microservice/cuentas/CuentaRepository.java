package microservice.cuentas;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaRepository extends JpaRepository<Cuenta, String> {
        Optional<Cuenta> findByBancoAndTipoCuentaAndNumeroCuenta(
                        String banco, TipoCuenta tipoCuenta, String numeroCuenta);

        List<Cuenta> findByTipoDocumentoTitularAndNumeroDocumentoTitularAndEstado(
                        String tipoDocumentoTitular,
                        String numeroDocumentoTitular, int estado);

        Optional<Cuenta> findByNumeroCuenta(String numeroCuenta);
}