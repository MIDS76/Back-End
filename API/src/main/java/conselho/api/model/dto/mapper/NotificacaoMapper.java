package conselho.api.model.dto.mapper;

import conselho.api.model.dto.request.NotificacaoRequestDTO;
import conselho.api.model.dto.response.NotificacaoResponseDTO;
import conselho.api.model.entity.notification.Notificacao;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class NotificacaoMapper {

    private ModelMapper mapper;

    /**
     * Converte uma instância de {@link Notificacao} para um objeto {@link NotificacaoResponseDTO}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados de uma entidade {@link Notificacao}
     * para um objeto DTO {@link NotificacaoResponseDTO}, facilitando a transformação dos dados de domínio para um formato de resposta.
     * </p>
     *
     * @param notificacao a instância de {@link Notificacao} a ser convertida.
     * @return um objeto {@link NotificacaoResponseDTO} com os dados mapeados da entidade {@link Notificacao}.
     */
    public NotificacaoResponseDTO toResponse(Notificacao notificacao) {
        return mapper.map(notificacao, NotificacaoResponseDTO.class);
    }


    /**
     * Converte um objeto {@link NotificacaoRequestDTO} para uma instância de {@link Notificacao}.
     * <p>
     * Este método utiliza o {@link ModelMapper} para mapear os dados de um objeto {@link NotificacaoRequestDTO}
     * para uma entidade {@link Notificacao}, facilitando a conversão de dados de entrada em entidades do modelo de domínio.
     * </p>
     *
     * @param notificacao o objeto do tipo {@link NotificacaoRequestDTO} a ser convertido.
     * @return uma instância de {@link Notificacao} com os dados mapeados do objeto {@link NotificacaoRequestDTO}.
     */
    public Notificacao toNotificacao(NotificacaoRequestDTO notificacao) {
        return mapper.map(notificacao, Notificacao.class);
    }

    /**
     * Converte uma instância de {@link Page} de {@link Notificacao} para uma instância de {@link Page} de {@link NotificacaoResponseDTO}.
     * <p>
     * Este método mapeia uma página de entidades {@link Notificacao} para uma página de objetos DTO {@link NotificacaoResponseDTO}.
     * Ele utiliza o método {@link #toResponse} para mapear cada entidade de {@link Notificacao} para seu respectivo DTO.
     * </p>
     *
     * @param notificacoes a instância de {@link Page} contendo as entidades {@link Notificacao} a serem convertidas.
     * @return uma instância de {@link Page} contendo os objetos {@link NotificacaoResponseDTO} mapeados das entidades.
     */
    public List<NotificacaoResponseDTO> toResponse(List<Notificacao> notificacoes) {

        return notificacoes.stream()
                .map(this::toResponse).toList();

    }
}