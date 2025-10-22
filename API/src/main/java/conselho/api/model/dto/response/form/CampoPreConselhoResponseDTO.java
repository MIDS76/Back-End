package conselho.api.model.dto.response.form;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Data
public class CampoPreConselhoResponseDTO extends CampoFormularioResponseDTO {
    private String titulo;
    private String descricao;
}
