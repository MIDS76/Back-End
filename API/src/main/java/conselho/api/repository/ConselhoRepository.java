package conselho.api.repository;

import conselho.api.model.entity.conselho.Conselho;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConselhoRepository extends JpaRepository<Conselho, Long> {

}