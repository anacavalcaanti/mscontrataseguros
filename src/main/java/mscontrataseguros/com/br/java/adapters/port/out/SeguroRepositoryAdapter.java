package mscontrataseguros.com.br.java.adapters.port.out;

import mscontrataseguros.com.br.java.adapters.entities.SeguroEntity;
import mscontrataseguros.com.br.java.core.model.Seguro;
import mscontrataseguros.com.br.java.core.port.out.SeguroRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class SeguroRepositoryAdapter implements SeguroRepository {

    private final SeguroRepositoryJpa seguroRepositoryJpa;

    public SeguroRepositoryAdapter(SeguroRepositoryJpa seguroRepositoryJpa) {
        this.seguroRepositoryJpa = seguroRepositoryJpa;
    }

    @Override
    public Seguro salvar(Seguro seguro) {
        SeguroEntity entity = toEntity(seguro);
        SeguroEntity saved = seguroRepositoryJpa.save(entity);
        return toDomain(saved);
    }

    @Override
    public List<Seguro> buscarTodos() {
        return seguroRepositoryJpa.findAll()
                .stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    // Conversão Domínio -> Entity
    private SeguroEntity toEntity(Seguro seguro) {
        SeguroEntity entity = new SeguroEntity();
        entity.setId(seguro.getId());
        entity.setClienteId(seguro.getClienteId());
        entity.setTipo(seguro.getTipo());
        entity.setDataContratacao(seguro.getDataContratacao());
        return entity;
    }

    // Conversão Entity -> Domínio
    private Seguro toDomain(SeguroEntity entity) {
        Seguro seguro = new Seguro();
        seguro.setId(entity.getId());
        seguro.setClienteId(entity.getClienteId());
        seguro.setTipo(entity.getTipo());
        seguro.setDataContratacao(entity.getDataContratacao());
        return seguro;
    }
}
