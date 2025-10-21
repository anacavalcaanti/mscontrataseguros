package mscontrataseguros.com.br.java.adapters.port.out;

import mscontrataseguros.com.br.java.adapters.entities.SeguroEntity;
import mscontrataseguros.com.br.java.core.model.Seguro;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class SeguroRepositoryAdapterTest {

    private SeguroRepositoryJpa seguroRepositoryJpa;
    private SeguroRepositoryAdapter adapter;

    @BeforeEach
    void setup() {
        seguroRepositoryJpa = mock(SeguroRepositoryJpa.class);
        adapter = new SeguroRepositoryAdapter(seguroRepositoryJpa);
    }

    @Test
    void deveSalvarSeguro() {
        // Arrange
        Seguro seguro = new Seguro();
        seguro.setId(1L);
        seguro.setClienteId(10L);
        seguro.setTipo(TipoSeguroEnum.PRATA);
        seguro.setDataContratacao(LocalDate.now());

        SeguroEntity savedEntity = new SeguroEntity();
        savedEntity.setId(1L);
        savedEntity.setClienteId(10L);
        savedEntity.setTipo(TipoSeguroEnum.PRATA);
        savedEntity.setDataContratacao(seguro.getDataContratacao());

        when(seguroRepositoryJpa.save(any(SeguroEntity.class))).thenReturn(savedEntity);

        // Act
        Seguro resultado = adapter.salvar(seguro);

        // Assert
        assertNotNull(resultado);
        assertEquals(seguro.getId(), resultado.getId());
        assertEquals(seguro.getClienteId(), resultado.getClienteId());
        assertEquals(seguro.getTipo(), resultado.getTipo());
        assertEquals(seguro.getDataContratacao(), resultado.getDataContratacao());

        ArgumentCaptor<SeguroEntity> captor = ArgumentCaptor.forClass(SeguroEntity.class);
        verify(seguroRepositoryJpa, times(1)).save(captor.capture());
        SeguroEntity capturado = captor.getValue();
        assertEquals(seguro.getId(), capturado.getId());
        assertEquals(seguro.getClienteId(), capturado.getClienteId());
        assertEquals(seguro.getTipo(), capturado.getTipo());
        assertEquals(seguro.getDataContratacao(), capturado.getDataContratacao());
    }

    @Test
    void deveBuscarTodosSeguros() {

        SeguroEntity s1 = new SeguroEntity();
        s1.setId(1L);
        s1.setClienteId(100L);
        s1.setTipo(TipoSeguroEnum.BRONZE);
        s1.setDataContratacao(LocalDate.now());

        SeguroEntity s2 = new SeguroEntity();
        s2.setId(2L);
        s2.setClienteId(200L);
        s2.setTipo(TipoSeguroEnum.OURO);
        s2.setDataContratacao(LocalDate.now());

        when(seguroRepositoryJpa.findAll()).thenReturn(Arrays.asList(s1, s2));

        List<Seguro> lista = adapter.buscarTodos();

        assertNotNull(lista);
        assertEquals(2, lista.size());
        assertEquals(100L, lista.get(0).getClienteId());
        assertEquals(TipoSeguroEnum.BRONZE, lista.get(0).getTipo());
        assertEquals(200L, lista.get(1).getClienteId());
        assertEquals(TipoSeguroEnum.OURO, lista.get(1).getTipo());

        verify(seguroRepositoryJpa, times(1)).findAll();
    }
}
