package microservice.core;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CoreService {

    private final CoreRepository repository;

    public Core crearCuenta(Core cuenta) {
        repository.findByNumeroCuenta(cuenta.getNumeroCuenta())
                .ifPresent(c -> {
                    throw new IllegalArgumentException(
                            "La cuenta con número " + cuenta.getNumeroCuenta() + " ya existe");
                });
        cuenta.setIdTx(UUID.randomUUID().toString());
        return repository.save(cuenta);
    }

    public Core actualizarCuenta(String numeroCuenta, Core cuentaActualizada) {
        Core cuenta = repository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada"));
        cuenta.setEstado(cuentaActualizada.getEstado());
        cuenta.setPropia(cuentaActualizada.isPropia());
        return repository.save(cuenta);
    }

    public List<Core> listarCuentas() {
        return repository.findAll();
    }

    public Core obtenerCuentaPorNumero(String numeroCuenta) {
        return repository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada"));
    }
}