package microservice.bancos;

import java.util.List;
import java.util.UUID;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BancoService {

    private final BancoRepository repository;

    public Banco crearBanco(Banco banco) {
        repository.findByNombreAndEnabledTrue(banco.getNombre())
                .ifPresent(b -> {
                    throw new IllegalArgumentException("El banco '" + banco.getNombre() + "' ya existe");
                });
        banco.setIdTx(UUID.randomUUID().toString());

        return repository.save(banco);
    }

    public List<Banco> listarActivos() {
        return repository.findByEnabledTrue();
    }

    public Banco consultarBanco(String idTx) {
        return repository.findById(idTx)
                .filter(Banco::isEnabled)
                .orElseThrow(() -> new IllegalArgumentException("Banco no encontrado o deshabilitado"));
    }

    public Banco actualizarBanco(String idTx, Banco bancoActualizado) {
        Banco banco = consultarBanco(idTx);
        banco.setNombre(bancoActualizado.getNombre());
        banco.setAhorros(bancoActualizado.isAhorros());
        banco.setDepositoelectronico(bancoActualizado.isDepositoelectronico());
        banco.setCorriente(bancoActualizado.isCorriente());
        banco.setLongMax(bancoActualizado.getLongMax());
        banco.setLongMin(bancoActualizado.getLongMin());
        return repository.save(banco);
    }

    public Banco toggleEstado(String idTx) {
        Banco banco = consultarBanco(idTx);
        banco.setEnabled(!banco.isEnabled());
        return repository.save(banco);
    }
}
