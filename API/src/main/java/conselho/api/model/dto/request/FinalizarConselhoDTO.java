package conselho.api.model.dto.request;

import conselho.api.model.entity.user.Usuario;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FinalizarConselhoDTO {
    private Long conselhoId;
    private List<Usuario> alunosConversaParticular;
}
