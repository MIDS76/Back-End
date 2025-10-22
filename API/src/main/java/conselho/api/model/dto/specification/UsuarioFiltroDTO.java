package conselho.api.model.dto.specification;

import conselho.api.model.entity.user.UsuarioRoles;
import lombok.Data;

@Data
public class UsuarioFiltroDTO {
    private UsuarioRoles role;
    private String nome;
    private String email;
}
