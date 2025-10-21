package mscontrataseguros.com.br.java.core.usecase;

import mscontrataseguros.com.br.java.adapters.port.out.SeguroRepositoryAdapter;
import mscontrataseguros.com.br.java.core.model.Seguro;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ContrataSeguroUseCaseTest {

    private SeguroRepositoryAdapter repository;
    private RestTemplate restTemplate;
    private ContrataSeguroUseCase useCase;

    @BeforeEach
    void setup() {
        repository = mock(SeguroRepositoryAdapter.class);
        restTemplate = mock(RestTemplate.class);
        useCase = new ContrataSeguroUseCase(repository, restTemplate);
    }

    @Test
    void deveContratarSeguroComSucessoQuandoClienteExiste() {
        Long clienteId = 10L;
        String tipo = "OURO";

        when(restTemplate.getForEntity(anyString(), eq(String.class)))
                .thenReturn(ResponseEntity.ok("Cliente encontrado"));

        Seguro seguroSalvo = new Seguro();
        seguroSalvo.setClienteId(clienteId);
        seguroSalvo.setTipo(TipoSeguroEnum.OURO);
        seguroSalvo.setDataContratacao(LocalDate.now());

        when(repository.salvar(any(Seguro.class))).thenReturn(seguroSalvo);

        Seguro resultado = useCase.contratar(clienteId, tipo);

        assertNotNull(resultado);
        assertEquals(clienteId, resultado.getClienteId());
        assertEquals(TipoSeguroEnum.OURO, resultado.getTipo());
        assertNotNull(resultado.getDataContratacao());

        verify(restTemplate, times(1)).getForEntity(contains(clienteId.toString()), eq(String.class));
        verify(repository, times(1)).salvar(any(Seguro.class));
    }

    @Test
    void deveLancarExcecaoQuandoClienteNaoExiste() {
        Long clienteId = 99L;
        String tipo = "PRATA";

        when(restTemplate.getForEntity(anyString(), eq(String.class)))
                .thenThrow(HttpClientErrorException.NotFound.class);

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> useCase.contratar(clienteId, tipo));

        assertEquals("Cliente não encontrado na API de Cadastro", ex.getMessage());
        verify(repository, never()).salvar(any());
    }

    @Test
    void deveChamarFallbackQuandoServicoIndisponivel() {
        Long clienteId = 1L;
        String tipo = "BRONZE";

        RuntimeException cause = new RuntimeException("Timeout");

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> useCase.fallbackClienteNaoDisponivel(clienteId, tipo, cause));

        assertEquals("Serviço de Cadastro indisponível. Tente novamente mais tarde.", ex.getMessage());
    }

    @Test
    void deveListarTodosOsSeguros() {
        Seguro s1 = new Seguro();
        Seguro s2 = new Seguro();
        when(repository.buscarTodos()).thenReturn(Arrays.asList(s1, s2));

        List<Seguro> lista = useCase.listarTodos();


        assertNotNull(lista);
        assertEquals(2, lista.size());
        verify(repository, times(1)).buscarTodos();
    }
}
