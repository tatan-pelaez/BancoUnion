package microservice.bancos;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/bancos")
@RequiredArgsConstructor
public class BancoController {

    private final BancoService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Banco>> crearBanco(@Valid @RequestBody Banco banco) {
        Banco saved = service.crearBanco(banco);
        return ResponseEntity.ok(new ApiResponse<>(
                saved.getIdTx(),
                "Banco creado con éxito",
                null));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Banco>>> listarActivos() {
        List<Banco> bancos = service.listarActivos();
        return ResponseEntity.ok(new ApiResponse<>(
                null,
                null,
                bancos));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Banco>> consultarBanco(@PathVariable String id) {
        Banco banco = service.consultarBanco(id);
        return ResponseEntity.ok(new ApiResponse<>(
                banco.getIdTx(),
                null,
                banco));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Banco>> actualizarBanco(
            @PathVariable String id,
            @Valid @RequestBody Banco banco) {
        Banco actualizado = service.actualizarBanco(id, banco);
        return ResponseEntity.ok(new ApiResponse<>(actualizado.getIdTx(), "Banco actualizado con éxito", null));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deshabilitarBanco(@PathVariable String id) {
        Banco banco = service.toggleEstado(id);
        String mensaje = banco.isEnabled() ? "Banco habilitado con éxito" : "Banco deshabilitado con éxito";
        return ResponseEntity.ok(new ApiResponse<>(id, mensaje, null));
    }
}