package mscontrataseguros.com.br.java.core.usecase;

import mscontrataseguros.com.br.java.adapters.dto.SeguroResponse;
import mscontrataseguros.com.br.java.adapters.port.out.SeguroRepositoryAdapter;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;
import mscontrataseguros.com.br.java.core.port.in.SimulaContatacaoInterface;
import org.springframework.stereotype.Service;

@Service
public class SimulaContratacaoUseCase  implements SimulaContatacaoInterface {

    private final SeguroRepositoryAdapter repositorio;
    private final String urlApiCadastro = "http://localhost:8081/api/clientes"; // API de cadastro

    public SimulaContratacaoUseCase(SeguroRepositoryAdapter repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public SeguroResponse simular(Long clienteId, TipoSeguroEnum tipo) {
        return new SeguroResponse(clienteId, tipo);
    }
}
