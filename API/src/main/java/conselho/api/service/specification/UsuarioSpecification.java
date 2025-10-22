package conselho.api.service.specification;

import conselho.api.model.dto.specification.UsuarioFiltroDTO;
import conselho.api.model.entity.user.Usuario;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class UsuarioSpecification {

    public static Specification<Usuario> filtrar(UsuarioFiltroDTO filtro) {
        return (root, query, cb) -> {
            List<Predicate> predicatesAnd = new ArrayList<>();
            List<Predicate> predicatesOr = new ArrayList<>();

            Optional.ofNullable(filtro.getNome())
                    .filter(nome -> !nome.isBlank())
                    .ifPresent(nome ->
                            predicatesOr.add(cb.like(
                                    cb.lower(root.get("nome")),
                                    "%" + nome.toLowerCase() + "%"
                            )));

            Optional.ofNullable(filtro.getEmail())
                    .filter(email -> !email.isBlank())
                    .ifPresent(email ->
                            predicatesOr.add(cb.like(
                                    cb.lower(root.get("email")),
                                    "%" + email.toLowerCase() + "%"
                            )));

            if (!predicatesOr.isEmpty()) {
                predicatesAnd.add(cb.or(predicatesOr.toArray(new Predicate[0])));
            }

            Optional.ofNullable(filtro.getRole())
                    .ifPresent(role ->
                            predicatesAnd.add(cb.equal(root.get("role"), role))
                    );

            return cb.and(predicatesAnd.toArray(new Predicate[0]));
        };
    }
}
