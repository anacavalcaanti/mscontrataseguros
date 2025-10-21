package mscontrataseguros.com.br.java.adapters.port.out;

import mscontrataseguros.com.br.java.adapters.entities.SeguroEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeguroRepositoryJpa extends JpaRepository<SeguroEntity, Long> {

}
