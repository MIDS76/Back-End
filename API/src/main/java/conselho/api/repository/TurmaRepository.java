package conselho.api.repository;

import conselho.api.model.entity.Turma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface TurmaRepository extends JpaRepository<Turma, Long> , JpaSpecificationExecutor<Turma> {

    Optional<Turma> findByNomeCurso(String nomeCurso);
}
