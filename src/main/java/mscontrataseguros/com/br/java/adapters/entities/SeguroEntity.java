package mscontrataseguros.com.br.java.adapters.entities;
import jakarta.persistence.*;
import mscontrataseguros.com.br.java.core.model.TipoSeguroEnum;

import java.time.LocalDate;

@Entity
@Table(name = "seguros")
public class SeguroEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long clienteId;

    @Enumerated(EnumType.STRING)
    private TipoSeguroEnum tipo;

    private LocalDate dataContratacao;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }

    public TipoSeguroEnum getTipo() { return tipo; }
    public void setTipo(TipoSeguroEnum tipo) { this.tipo = tipo; }

    public LocalDate getDataContratacao() { return dataContratacao; }
    public void setDataContratacao(LocalDate dataContratacao) { this.dataContratacao = dataContratacao; }
}
