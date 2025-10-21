package mscontrataseguros.com.br.java.core.port.in;

import mscontrataseguros.com.br.java.adapters.dto.SeguroResponse;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;

public interface SimulaContatacaoInterface {
     SeguroResponse simular(Long clienteId, TipoSeguroEnum tipo);
    }

