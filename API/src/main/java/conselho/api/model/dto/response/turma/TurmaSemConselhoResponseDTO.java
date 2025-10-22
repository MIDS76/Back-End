package conselho.api.model.dto.response.turma;

import conselho.api.model.dto.response.ResponseDTO;
import conselho.api.model.dto.response.user.UsuarioSemTurmaDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class TurmaSemConselhoResponseDTO implements ResponseDTO {

    private Long id;
    private String codigoTurma;
    private String nomeCurso;

    private List<UsuarioSemTurmaDTO> usuarios;

}
