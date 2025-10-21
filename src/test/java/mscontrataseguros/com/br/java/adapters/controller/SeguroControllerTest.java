package mscontrataseguros.com.br.java.adapters.controller;

import mscontrataseguros.com.br.java.adapters.dto.SeguroRequest;
import mscontrataseguros.com.br.java.adapters.dto.SeguroResponse;
import mscontrataseguros.com.br.java.core.model.Seguro;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import mscontrataseguros.com.br.java.core.port.in.ContrataSeguroInterface;
import mscontrataseguros.com.br.java.core.port.in.SimulaContatacaoInterface;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SeguroControllerTest {

    private ContrataSeguroInterface contratar;
    private SimulaContatacaoInterface simular;
    private SeguroController controller;

    @BeforeEach
    void setup() {
        contratar = mock(ContrataSeguroInterface.class);
        simular = mock(SimulaContatacaoInterface.class);
        controller = new SeguroController(contratar, simular);
    }

    @Test
    void deveSimularSeguroComSucesso() {
        // Arrange
        Long clienteId = 1L;
        TipoSeguroEnum tipo = TipoSeguroEnum.OURO;
        SeguroRequest request = new SeguroRequest(clienteId, tipo.name());
        SeguroResponse esperado = new SeguroResponse(clienteId, tipo);

        when(simular.simular(clienteId, tipo)).thenReturn(esperado);

        SeguroResponse resposta = controller.simular(request);

        assertNotNull(resposta);
        assertEquals(esperado, resposta);
        verify(simular, times(1)).simular(clienteId, tipo);
        verifyNoMoreInteractions(simular);
    }

    @Test
    void deveContratarSeguroComSucesso() {
        Long clienteId = 2L;
        String tipo = "PRATA";
        SeguroRequest request = new SeguroRequest(clienteId, tipo);

        Seguro seguroMock = new Seguro();
        seguroMock.setClienteId(clienteId);
        seguroMock.setTipo(TipoSeguroEnum.valueOf(tipo));

        when(contratar.contratar(clienteId, tipo)).thenReturn(seguroMock);

        SeguroResponse resposta = controller.contratar(request);

        assertNotNull(resposta);
        assertEquals(clienteId, resposta.clienteId());
        assertEquals(TipoSeguroEnum.valueOf(tipo), resposta.tipo());
        ArgumentCaptor<Long> idCaptor = ArgumentCaptor.forClass(Long.class);
        ArgumentCaptor<String> tipoCaptor = ArgumentCaptor.forClass(String.class);
        verify(contratar).contratar(idCaptor.capture(), tipoCaptor.capture());

        assertEquals(clienteId, idCaptor.getValue());
        assertEquals(tipo, tipoCaptor.getValue());
    }
}
