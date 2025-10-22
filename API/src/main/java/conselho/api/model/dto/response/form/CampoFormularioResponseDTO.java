package conselho.api.model.dto.response.form;


import conselho.api.model.dto.response.conselho.ConselhoResponseDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public abstract class CampoFormularioResponseDTO {

    private Long id;
    private String pontosFortes;
    private String oportunidadesMelhoria;
    private String sugestoes;

    private ConselhoResponseDTO conselho;
}
