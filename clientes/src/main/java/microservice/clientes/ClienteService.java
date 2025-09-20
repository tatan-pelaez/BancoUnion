package microservice.clientes;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente guardarCliente(Cliente cliente) {
        log.info("Request recibido para guardar cliente: {}", cliente);

        Optional<Cliente> existente = repository.findByTipoDocumentoAndNumeroDocumento(
                cliente.getTipoDocumento(), cliente.getNumeroDocumento());

        if (existente.isPresent()) {
            log.warn("Cliente ya registrado: {} {}", cliente.getTipoDocumento(), cliente.getNumeroDocumento());
            throw new IllegalArgumentException(
                    "Cliente " + cliente.getTipoDocumento() + " " + cliente.getNumeroDocumento() + " ya existe.");
        }

        Cliente saved = repository.save(cliente);
        log.info("Respuesta de BD: {}", saved);
        return saved;
    }

    public Cliente actualizarCliente(Cliente cliente) {
        log.info("Request recibido para actualizar cliente: {}", cliente);

        Cliente existente = repository.findById(cliente.getIdTx())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cliente no se encuentra registrado."));

        existente.setPrimerNombre(cliente.getPrimerNombre());
        existente.setSegundoNombre(cliente.getSegundoNombre());
        existente.setPrimerApellido(cliente.getPrimerApellido());
        existente.setSegundoApellido(cliente.getSegundoApellido());
        existente.setTelefono(cliente.getTelefono());
        existente.setCorreElectronico(cliente.getCorreElectronico());

        Cliente actualizado = repository.save(existente);
        log.info("Cliente actualizado: {}", actualizado);
        return actualizado;
    }

    public Cliente consultarCliente(String tipoDocumento, String numeroDocumento) {
        log.info("Consultando cliente: {} {}", tipoDocumento, numeroDocumento);

        return repository.findByTipoDocumentoAndNumeroDocumento(tipoDocumento, numeroDocumento)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cliente " + tipoDocumento + " " + numeroDocumento + " no se encuentra registrado."));
    }

    public List<Cliente> consultarTodosClientes() {
        return repository.findAll();
    }
}