package mscontrataseguros.com.br.java.core.model;

import java.time.LocalDate;

public class Seguro {
    private Long id;
    private Long clienteId;
    private TipoSeguroEnum tipo;
    private LocalDate dataContratacao;



    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDataContratacao() {
        return dataContratacao;
    }

    public void setDataContratacao(LocalDate dataContratacao) {
        this.dataContratacao = dataContratacao;
    }

    public TipoSeguroEnum getTipo() {
        return tipo;
    }

    public void setTipo(TipoSeguroEnum tipo) {
        this.tipo = tipo;
    }
}


