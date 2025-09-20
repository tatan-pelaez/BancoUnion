package microservice.cuentas;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import microservice.cuentas.auditoria.AuditTransactionService;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

        private final AuditTransactionService auditService;

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex,
                        HttpServletRequest request) {
                ErrorResponse response = new ErrorResponse(null, ex.getBindingResult()
                                .getFieldErrors()
                                .stream()
                                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                                .collect(Collectors.joining(", ")));
                String metodo = request.getMethod() != null ? request.getMethod() : "DESCONOCIDO";
                String ruta = request.getRequestURI() != null ? request.getRequestURI() : "DESCONOCIDO";
                String reqStr = null;
                String respStr = response != null ? response.toString() : "Sin respuesta";
                String err = ex.getMessage() != null ? ex.getMessage() : "Sin mensaje de error";

                auditService.registrarAuditoria(metodo, ruta, reqStr, respStr, false, err);
                return ResponseEntity.badRequest().body(response);
        }

        @ExceptionHandler(IllegalArgumentException.class)
        public ResponseEntity<ErrorResponse> handleIllegalArgument(IllegalArgumentException ex,
                        HttpServletRequest request) {
                ErrorResponse response = new ErrorResponse(null, ex.getMessage());
                String metodo = request.getMethod() != null ? request.getMethod() : "DESCONOCIDO";
                String ruta = request.getRequestURI() != null ? request.getRequestURI() : "DESCONOCIDO";
                String reqStr = null;
                String respStr = response != null ? response.toString() : "Sin respuesta";
                String err = ex.getMessage() != null ? ex.getMessage() : "Sin mensaje de error";
                auditService.registrarAuditoria(metodo, ruta, reqStr, respStr, false, err);
                return ResponseEntity.badRequest().body(response);
        }

        @ExceptionHandler(RuntimeException.class)
        public ResponseEntity<ErrorResponse> handleRuntime(RuntimeException ex, HttpServletRequest request) {
                ErrorResponse response = new ErrorResponse(null, ex.getMessage());
                String metodo = request.getMethod() != null ? request.getMethod() : "DESCONOCIDO";
                String ruta = request.getRequestURI() != null ? request.getRequestURI() : "DESCONOCIDO";
                String reqStr = null;
                String respStr = response != null ? response.toString() : "Sin respuesta";
                String err = ex.getMessage() != null ? ex.getMessage() : "Sin mensaje de error";
                auditService.registrarAuditoria(metodo, ruta, reqStr, respStr, false, err);
                return ResponseEntity.badRequest().body(response);
        }
}
