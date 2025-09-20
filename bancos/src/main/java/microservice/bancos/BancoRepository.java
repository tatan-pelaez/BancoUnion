package microservice.bancos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface BancoRepository extends JpaRepository<Banco, String> {
    List<Banco> findByEnabledTrue();

    Optional<Banco> findByNombreAndEnabledTrue(String nombre);
}
