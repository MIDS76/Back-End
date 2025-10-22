package conselho.api.model.dto.response.user;

import conselho.api.model.entity.user.UsuarioRoles;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UsuarioSemTurmaDTO {
    private Long id;
    private UsuarioRoles role;
    private String nome;
    private String email;
}
