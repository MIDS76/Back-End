package conselho.api.model.dto.response.form;

import conselho.api.model.dto.response.user.UsuarioSemTurmaDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
public class CampoPreConselhoProfessorResponseDTO extends CampoPreConselhoUsuarioResponseDTO {
    UsuarioSemTurmaDTO professor;
    String unidadeCurricular;
}
