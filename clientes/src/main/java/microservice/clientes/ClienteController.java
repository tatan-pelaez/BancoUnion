package microservice.clientes;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/clientes")
@Slf4j
public class ClienteController {

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> guardarCliente(@Valid @RequestBody Cliente cliente) {
        Cliente saved = service.guardarCliente(cliente);
        ApiResponse<Void> response = new ApiResponse<>(
                saved.getIdTx(),
                "Cliente " + saved.getNumeroDocumento() + " almacenado de forma exitosa.", null);
        return ResponseEntity.ok(response);
    }

    @PostMapping("Actualizar")
    public ResponseEntity<ApiResponse<Void>> actualizarCliente(@Valid @RequestBody Cliente cliente) {
        Cliente actualizado = service.actualizarCliente(cliente);
        ApiResponse<Void> response = new ApiResponse<>(actualizado.getIdTx(),
                "Cliente " + actualizado.getNumeroDocumento() + " actualizado de forma exitosa.", null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{tipoDoc}_{numDoc}")
    public ResponseEntity<ApiResponse<Cliente>> consultarCliente(@PathVariable String tipoDoc,
            @PathVariable String numDoc) {
        Cliente cliente = service.consultarCliente(tipoDoc, numDoc);
        ApiResponse<Cliente> response = new ApiResponse<>(cliente.getIdTx(), null, cliente);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/Listar")
    public ResponseEntity<ApiResponse<List<Cliente>>> consultarTodosClientes() {
        List<Cliente> clientes = service.consultarTodosClientes();
        ApiResponse<List<Cliente>> response = new ApiResponse<>(null, null, clientes);
        return ResponseEntity.ok(response);
    }
}