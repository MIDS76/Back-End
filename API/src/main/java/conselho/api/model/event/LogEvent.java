package conselho.api.model.event;

import conselho.api.model.entity.notification.TipoNotificacao;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Builder
public record LogEvent(TipoNotificacao tipo, String mensagem) {
}