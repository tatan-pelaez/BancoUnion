package microservice.cuentas;

import java.text.Collator;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import microservice.cuentas.banco.Banco;
import microservice.cuentas.banco.BancoClient;
import microservice.cuentas.cliente.Cliente;
import microservice.cuentas.cliente.ClienteClient;
import microservice.cuentas.core.Core;
import microservice.cuentas.core.CoreClient;
import microservice.cuentas.core.EstadoCuenta;

@Service
public class CuentaService {

    private final CuentaRepository repository;
    private final BancoClient bancoClient;
    private final ClienteClient clienteClient;
    private final CoreClient coreClient;

    public CuentaService(CuentaRepository repository, BancoClient bancoClient, ClienteClient clienteClient,
            CoreClient coreClient) {
        this.repository = repository;
        this.bancoClient = bancoClient;
        this.clienteClient = clienteClient;
        this.coreClient = coreClient;
    }

    @Transactional
    public Cuenta inscribirCuenta(Cuenta dto) {

        Banco banco = bancoClient.getBancoById(dto.getBanco());

        if (banco == null) {
            throw new RuntimeException("Banco no encontrado");
        }

        if (banco.getNombre().equalsIgnoreCase("Banco Unión")) {
            if ((dto.getTipoCuenta() != TipoCuenta.AHORRO)) {
                throw new RuntimeException("Cuenta no habilitada para este banco.");
            }

            this.verificarNumeroCuenta(dto, banco);

            Core core = coreClient.getCoreById(dto.getNumeroCuenta());

            if (core == null) {
                throw new RuntimeException("La cuenta no se encuentra registrada en " + banco.getNombre() + ".");
            }

            if (core.getEstado() != EstadoCuenta.VIGENTE) {
                throw new RuntimeException("La cuenta debe estar Vigente.");
            }

            if (core.isPropia()) {
                throw new RuntimeException("La cuenta no debe ser propia de un Usuario del Banco.");
            }

            Cliente cliente = clienteClient.getClienteById(dto.getTipoDocumentoTitular(),
                    dto.getNumeroDocumentoTitular());

            if (cliente == null) {
                throw new RuntimeException("No es cliente de " + banco.getNombre() + ".");
            }

            if (!cliente.getNumeroDocumento().equalsIgnoreCase(dto.getNumeroDocumentoTitular())
                    || !cliente.getTipoDocumento().equalsIgnoreCase(dto.getTipoDocumentoTitular())) {
                throw new RuntimeException("Datos no pertenecen al titular de la cuenta.");
            }

        } else {
            if ((dto.getTipoCuenta() == TipoCuenta.AHORRO && !banco.isAhorros())
                    || (dto.getTipoCuenta() == TipoCuenta.CORRIENTE && !banco.isCorriente())
                    || (dto.getTipoCuenta() == TipoCuenta.DEPOSITO_ELECTRONICO && !banco.isDepositoelectronico())) {
                throw new RuntimeException("Cuenta no habilitada para este banco");
            }

            if (dto.getTipoCuenta() == TipoCuenta.DEPOSITO_ELECTRONICO) {
                if (dto.getCelular() == null || dto.getCelular().isBlank()) {
                    throw new RuntimeException("Para depósitos electrónicos, el campo 'celular' es obligatorio");
                }
                if (!dto.getCelular().matches("\\d{10}")) {
                    throw new RuntimeException("El celular debe ser de 10 dígitos.");
                }
                dto.setNumeroCuenta(dto.getCelular());
            } else {
                this.verificarNumeroCuenta(dto, banco);
            }

        }

        if (repository.findByBancoAndTipoCuentaAndNumeroCuenta(
                dto.getBanco(),
                dto.getTipoCuenta(),
                dto.getNumeroCuenta()).isPresent()) {
            throw new RuntimeException("Esta cuenta ya inscrita en los canales");
        }

        Cuenta cuenta = new Cuenta();
        cuenta.setCanal(dto.getCanal());
        cuenta.setIdTx(UUID.randomUUID().toString());
        cuenta.setBanco(banco.getIdTx());
        cuenta.setTipoCuenta(dto.getTipoCuenta());
        cuenta.setNumeroCuenta(dto.getNumeroCuenta());
        cuenta.setCelular(dto.getCelular());
        cuenta.setAlias(dto.getAlias());
        cuenta.setTipoDocumentoTitular(dto.getTipoDocumentoTitular());
        cuenta.setNumeroDocumentoTitular(dto.getNumeroDocumentoTitular());
        cuenta.setEstado(1);
        return repository.save(cuenta);
    }

    @Transactional()
    public List<Cuenta> consultarCuentasPorTitular(String tipoDocumento, String numeroDocumento) {
        return repository.findByTipoDocumentoTitularAndNumeroDocumentoTitularAndEstado(tipoDocumento, numeroDocumento,
                1);
    }

    @Transactional()
    public List<CuentaResponseDTO> consultarCuentas(String filtro) {
        List<Cuenta> cuentas = repository.findAll()
                .stream()
                .filter(c -> c.getEstado() == 1)
                .toList();

        Collator collator = Collator.getInstance(new Locale("es", "ES"));
        collator.setStrength(Collator.PRIMARY);

        Map<String, Banco> bancosCache = cuentas.stream()
                .map(Cuenta::getBanco)
                .filter(id -> id != null && !id.isBlank())
                .distinct()
                .collect(Collectors.toMap(
                        id -> id,
                        id -> {
                            try {
                                return bancoClient.getBancoById(id);
                            } catch (Exception ex) {
                                return null;
                            }
                        }));

        return cuentas.stream()
                .map(c -> {
                    String nombreCuenta = (c.getAlias() != null && !c.getAlias().isBlank())
                            ? c.getAlias()
                            : c.getNumeroDocumentoTitular();

                    Banco banco = bancosCache.get(c.getBanco());
                    String nombreBanco = banco != null && banco.getNombre() != null ? banco.getNombre() : "";

                    String permite = banco != null ? obtenerTiposPermitidos(banco) : "";

                    return new CuentaResponseDTO(
                            nombreBanco,
                            c.getTipoCuenta(),
                            (c.getTipoCuenta() == TipoCuenta.DEPOSITO_ELECTRONICO ? null : c.getNumeroCuenta()),
                            (c.getTipoCuenta() == TipoCuenta.DEPOSITO_ELECTRONICO ? c.getCelular() : null),
                            nombreCuenta,
                            c.getTipoDocumentoTitular(),
                            c.getNumeroDocumentoTitular(),
                            permite);
                })
                .filter(dto -> {
                    if (filtro == null || filtro.isBlank())
                        return true;
                    String lower = filtro.toLowerCase();
                    return (dto.getBanco() != null && dto.getBanco().toLowerCase().contains(lower))
                            || (dto.getTipoCuenta() != null && dto.getTipoCuenta().name().toLowerCase().contains(lower))
                            || (dto.getNumeroCuenta() != null && dto.getNumeroCuenta().toLowerCase().contains(lower))
                            || (dto.getNombreCuenta() != null && dto.getNombreCuenta().toLowerCase().contains(lower));
                })
                .sorted(Comparator
                        .comparing((CuentaResponseDTO dto) -> normalize(dto.getBanco()),
                                (a, b) -> collator.compare(a, b))
                        .thenComparing(dto -> normalize(dto.getNombreCuenta()), (a, b) -> collator.compare(a, b)))
                .collect(Collectors.toList());
    }

    @Transactional
    public void inactivarCuenta(String numeroCuenta) {
        Cuenta cuenta = repository.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new RuntimeException("Cuenta no existe o ya está inactiva"));
        System.out.println(cuenta);
        if (cuenta.getEstado() != 1) {
            throw new RuntimeException("Cuenta no existe o ya está inactiva");
        }

        System.out.println("Llega a esta linea");
        cuenta.setEstado(0);
        System.out.println(cuenta);
        repository.saveAndFlush(cuenta);
    }

    private String normalize(String s) {
        if (s == null)
            return "";
        String n = Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .replaceAll("\\s+", " ")
                .trim();
        return n;
    }

    private void verificarNumeroCuenta(Cuenta dto, Banco banco) {
        if (dto.getNumeroCuenta() == null || dto.getNumeroCuenta().isBlank()) {
            throw new RuntimeException(
                    "Para cuentas de Ahorro o Corriente, el campo 'numeroCuenta' es obligatorio");
        }
        if (dto.getNumeroCuenta().length() < banco.getLongMin()
                || dto.getNumeroCuenta().length() > banco.getLongMax()) {
            throw new RuntimeException("Longitud de Número de cuenta no permitido.");
        }
    }

    private String obtenerTiposPermitidos(Banco banco) {
        List<String> tipos = new ArrayList<>();

        if (banco.isAhorros()) {
            tipos.add("AHORROS");
        }
        if (banco.isCorriente()) {
            tipos.add("CORRIENTE");
        }
        if (banco.isDepositoelectronico()) {
            tipos.add("DEPOSITO ELECTRÓNICO");
        }

        return String.join(", ", tipos);
    }
}