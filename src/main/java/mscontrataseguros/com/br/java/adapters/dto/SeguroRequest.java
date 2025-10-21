package mscontrataseguros.com.br.java.adapters.dto;

public record SeguroRequest(
        Long clienteId,
        String tipoSeguro
) {}
