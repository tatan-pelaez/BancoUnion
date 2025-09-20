package microservice.cuentas.auditoria;

import java.util.Arrays;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditAspect {

    private final AuditTransactionService auditService;

    public AuditAspect(AuditTransactionService auditService) {
        this.auditService = auditService;
    }

    @Around("execution(* microservice.cuentas.CuentaService.*(..))")
    public Object auditarMetodosCuentaService(ProceedingJoinPoint joinPoint) throws Throwable {
        String metodo = joinPoint.getSignature().toShortString();
        String request = Arrays.toString(joinPoint.getArgs()); // argumentos del método
        Object result;
        try {
            result = joinPoint.proceed();
            String responseStr = result != null ? result.toString() : null;
            auditService.registrarAuditoria(
                    "SERVICE",
                    metodo,
                    request,
                    responseStr,
                    true,
                    null);
            return result;
        } catch (Throwable ex) {
            auditService.registrarAuditoria(
                    "SERVICE",
                    metodo,
                    request,
                    null,
                    false,
                    ex.getMessage());
            throw ex;
        }
    }
}