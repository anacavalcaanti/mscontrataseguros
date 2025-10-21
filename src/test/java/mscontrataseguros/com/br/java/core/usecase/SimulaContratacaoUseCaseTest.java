package mscontrataseguros.com.br.java.core.usecase;

import mscontrataseguros.com.br.java.adapters.dto.SeguroResponse;
import mscontrataseguros.com.br.java.adapters.port.out.SeguroRepositoryAdapter;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

class SimulaContratacaoUseCaseTest {

    private SeguroRepositoryAdapter repositorio;
    private SimulaContratacaoUseCase useCase;

    @BeforeEach
    void setup() {
        repositorio = mock(SeguroRepositoryAdapter.class);
        useCase = new SimulaContratacaoUseCase(repositorio);
    }

    @Test
    void deveSimularSeguroComSucesso() {
        Long clienteId = 1L;
        TipoSeguroEnum tipo = TipoSeguroEnum.BRONZE;

        SeguroResponse resposta = useCase.simular(clienteId, tipo);

        assertNotNull(resposta);
        assertEquals(clienteId, resposta.clienteId());
        assertEquals(tipo, resposta.tipo());
        assertEquals(0L, resposta.id());
        assertNull(resposta.dataContratacao());
    }

    @Test
    void deveSimularOutroTipoDeSeguro() {
        Long clienteId = 2L;
        TipoSeguroEnum tipo = TipoSeguroEnum.OURO;

        SeguroResponse resposta = useCase.simular(clienteId, tipo);

        assertNotNull(resposta);
        assertEquals(clienteId, resposta.clienteId());
        assertEquals(tipo, resposta.tipo());
        assertEquals(0L, resposta.id());
        assertNull(resposta.dataContratacao());
    }
}
