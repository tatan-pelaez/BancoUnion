package microservice.core;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CoreRepository extends JpaRepository<Core, String> {
    Optional<Core> findByNumeroCuenta(String numeroCuenta);
}