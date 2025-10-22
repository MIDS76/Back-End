package conselho.api.model.dto.response;

import conselho.api.model.dto.response.user.UsuarioSemTurmaDTO;
import conselho.api.model.entity.user.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class SalaChatResponseDTO {

    private Long id;
    private List<UsuarioSemTurmaDTO> usuarios;
    private List<MensagemResponseDTO> mensagens;
}
