package conselho.api.model.dto.response.user;

import conselho.api.model.dto.response.ResponseDTO;
import conselho.api.model.dto.response.turma.TurmaResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponseDTO extends UsuarioSemTurmaDTO implements ResponseDTO {
    private List<TurmaResponseDTO> turmas;
}
