package conselho.api.model.dto.response;

import conselho.api.model.entity.notification.TipoNotificacao;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificacaoResponseDTO implements ResponseDTO {
     Long id;
     TipoNotificacao tipo;
     LocalTime horario;
     String mensagem;
}

