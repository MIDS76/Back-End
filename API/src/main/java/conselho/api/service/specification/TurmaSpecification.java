package conselho.api.service.specification;

import conselho.api.model.dto.specification.TurmaFiltroDTO;
import conselho.api.model.entity.Turma;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TurmaSpecification {

    public static Specification<Turma> filtrar(TurmaFiltroDTO filtro) {
        return (root, query, cb) -> {
            List<Predicate> predicatesAnd = new ArrayList<>();
            List<Predicate> predicatesOr = new ArrayList<>();

            Optional.ofNullable(filtro.getCodigoTurma())
                    .filter(codigoTurma -> !codigoTurma.isBlank())
                    .ifPresent(codigoTurma ->
                            predicatesOr.add(cb.like(
                                    cb.lower(root.get("codigoTurma")),
                                    "%" + codigoTurma.toLowerCase() + "%"
                            )));

            Optional.ofNullable(filtro.getNomeCurso())
                    .filter(nomeCurso -> !nomeCurso.isBlank())
                    .ifPresent(nomeCurso ->
                            predicatesOr.add(cb.like(
                                    cb.lower(root.get("nomeCurso")),
                                    "%" + nomeCurso.toLowerCase() + "%"
                            )));

            if (!predicatesOr.isEmpty()) {
                predicatesAnd.add(cb.or(predicatesOr.toArray(new Predicate[0])));
            }

            Optional.ofNullable(filtro.getUsuario())
                    .ifPresent(usuarios ->
                            predicatesAnd.add(root.get("usuarios").in(usuarios))
                    );

            return cb.and(predicatesAnd.toArray(new Predicate[0]));
        };
    }
}

