package mscontrataseguros.com.br.java.core.port.out;

import mscontrataseguros.com.br.java.core.model.Seguro;

import java.util.List;

public interface SeguroRepository {
    Seguro salvar(Seguro seguro);
    List<Seguro> buscarTodos();
}

