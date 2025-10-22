package conselho.api.model.dto.response.conselho;

import conselho.api.model.dto.response.ResponseDTO;
import conselho.api.model.dto.response.turma.TurmaSemConselhoResponseDTO;
import conselho.api.model.dto.response.user.UsuarioResponseDTO;
import conselho.api.model.dto.response.user.UsuarioSemTurmaDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;


@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class ConselhoResponseDTO extends ConselhoSemTurmaResponseDTO {

     TurmaSemConselhoResponseDTO turma;

}

