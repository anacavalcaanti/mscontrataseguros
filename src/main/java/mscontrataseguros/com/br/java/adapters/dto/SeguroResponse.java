package mscontrataseguros.com.br.java.adapters.dto;


import mscontrataseguros.com.br.java.core.model.Seguro;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;

import java.time.LocalDate;

public record SeguroResponse(
        Long id,
        Long clienteId,
        TipoSeguroEnum tipo,
        LocalDate dataContratacao
) {

    public static SeguroResponse de(Seguro seguro) {
        return new SeguroResponse(
                seguro.getId(),
                seguro.getClienteId(),
                seguro.getTipo(),
                seguro.getDataContratacao()
        );
    }

    public SeguroResponse(Long clienteId, TipoSeguroEnum tipo) {
        this(0L, clienteId, tipo, null);
    }
}
