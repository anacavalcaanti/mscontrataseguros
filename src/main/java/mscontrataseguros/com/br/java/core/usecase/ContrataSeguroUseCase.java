package mscontrataseguros.com.br.java.core.usecase;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import mscontrataseguros.com.br.java.adapters.port.out.SeguroRepositoryAdapter;
import mscontrataseguros.com.br.java.core.model.Seguro;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import mscontrataseguros.com.br.java.core.port.in.ContrataSeguroInterface;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;

@Service
public class ContrataSeguroUseCase implements ContrataSeguroInterface {

    private final SeguroRepositoryAdapter repository;
    private final RestTemplate restTemplate;

    private final String urlApiCadastro = "http://localhost:8081/api/clientes"; // API de cadastro

    public ContrataSeguroUseCase(SeguroRepositoryAdapter repository, RestTemplate restTemplate) {
        this.repository = repository;
        this.restTemplate = restTemplate;
    }

    @Override
    @CircuitBreaker(name = "clienteCB", fallbackMethod = "fallbackClienteNaoDisponivel")
    public Seguro contratar(Long clienteId, String tipoSeguro) {
        if (!clienteExiste(clienteId)) {
            throw new RuntimeException("Cliente não encontrado na API de Cadastro");
        }

        Seguro seguro = new Seguro();
        seguro.setClienteId(clienteId);
        seguro.setTipo(TipoSeguroEnum.valueOf(tipoSeguro.toUpperCase()));
        seguro.setDataContratacao(LocalDate.now());

        return repository.salvar(seguro);
    }

    private boolean clienteExiste(Long clienteId) {
        try {
            restTemplate.getForEntity(urlApiCadastro + "/" + clienteId, String.class);
            return true;
        } catch (HttpClientErrorException.NotFound e) {
            return false;
        }
    }

    public Seguro fallbackClienteNaoDisponivel(Long clienteId, String tipoSeguro, Throwable t) {
        throw new RuntimeException("Serviço de Cadastro indisponível. Tente novamente mais tarde.");
    }

    public List<Seguro> listarTodos() {
        return repository.buscarTodos();
    }
}
