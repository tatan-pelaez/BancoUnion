package microservice.cuentas;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService service;

    @PostMapping
    public ResponseEntity<ApiResponse<Void>> inscribirCuenta(@Valid @RequestBody Cuenta cta) {
        Cuenta cuenta = service.inscribirCuenta(cta);
        return ResponseEntity.ok(new ApiResponse<Void>(cuenta.getIdTx(), "Cuenta inscrita con éxito", null));
    }

    @GetMapping("/{tipo}_{documento}")
    public ResponseEntity<ApiResponse<List<Cuenta>>> consultarCuentas(
            @PathVariable("tipo") String tipoDocumento,
            @PathVariable("documento") String numeroDocumento) {

        List<Cuenta> cuentas = service.consultarCuentasPorTitular(tipoDocumento, numeroDocumento);
        return ResponseEntity.ok(new ApiResponse<>(null, "Consulta exitosa", cuentas));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CuentaResponseDTO>>> consultarCuentas(
            @RequestParam(required = false) String filtro) {

        List<CuentaResponseDTO> cuentas = service.consultarCuentas(filtro);
        return ResponseEntity.ok(new ApiResponse<>(null, "Consulta exitosa", cuentas));
    }

    @PutMapping("/inactivar")
    public ResponseEntity<ApiResponse<Void>> inactivarCuenta(@RequestParam String numeroCuenta) {
        service.inactivarCuenta(numeroCuenta);
        return ResponseEntity.ok(new ApiResponse<>(null, "Cuenta inactivada con éxito", null));
    }

}