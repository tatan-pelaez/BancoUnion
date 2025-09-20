package microservice.core;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CoreController {

    private final CoreService service;

    @GetMapping
    public ResponseEntity<List<Core>> listarCuentas() {
        return ResponseEntity.ok(service.listarCuentas());
    }

    @GetMapping("/{numeroCuenta}")
    public ResponseEntity<Core> obtenerCuenta(@PathVariable String numeroCuenta) {
        return ResponseEntity.ok(service.obtenerCuentaPorNumero(numeroCuenta));
    }

    @PostMapping
    public ResponseEntity<Core> crearCuenta(@Valid @RequestBody Core cuenta) {
        Core creada = service.crearCuenta(cuenta);
        return ResponseEntity.ok(creada);
    }

    @PutMapping("/{numeroCuenta}")
    public ResponseEntity<Core> actualizarCuenta(@PathVariable String numeroCuenta,
            @Valid @RequestBody Core cuenta) {
        Core actualizada = service.actualizarCuenta(numeroCuenta, cuenta);
        return ResponseEntity.ok(actualizada);
    }
}