package mscontrataseguros.com.br.java.core.port.in;

import mscontrataseguros.com.br.java.core.model.Seguro;

public interface ContrataSeguroInterface {
    Seguro contratar(Long clienteId, String tipoSeguro);
}

