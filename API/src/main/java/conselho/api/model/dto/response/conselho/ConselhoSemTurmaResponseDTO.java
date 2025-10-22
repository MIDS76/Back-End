package conselho.api.model.dto.response.conselho;

import conselho.api.model.dto.response.ResponseDTO;
import conselho.api.model.dto.response.turma.TurmaSemConselhoResponseDTO;
import conselho.api.model.dto.response.user.UsuarioSemTurmaDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConselhoSemTurmaResponseDTO implements ResponseDTO {

     Long id;
     Date dataInicio;
     Date dataFim;
     List<UsuarioSemTurmaDTO> professores;

}

