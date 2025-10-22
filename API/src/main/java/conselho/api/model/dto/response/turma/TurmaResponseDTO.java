package conselho.api.model.dto.response.turma;

import conselho.api.model.dto.response.conselho.ConselhoSemTurmaResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class TurmaResponseDTO extends TurmaSemConselhoResponseDTO {

    private List<ConselhoSemTurmaResponseDTO> conselhos;
}
