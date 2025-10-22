package conselho.api.service;

import conselho.api.model.dto.mapper.NotificacaoMapper;
import conselho.api.model.dto.request.UsuarioRequestDTO;
import conselho.api.model.dto.response.NotificacaoResponseDTO;
import conselho.api.model.entity.notification.Notificacao;
import conselho.api.model.entity.notification.TipoNotificacao;
import conselho.api.model.entity.user.Usuario;
import conselho.api.model.entity.user.UsuarioRoles;
import conselho.api.repository.NotificacaoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificacaoService {

    private final SimpMessagingTemplate messagingTemplate;
    private final NotificacaoRepository repository;
    private final NotificacaoMapper mapper;
    private final UsuarioService usuarioService;

    @Transactional
    public void notificar(TipoNotificacao tipo, String mensagem) {
        Notificacao n = buildNotification(tipo, mensagem);
        log.info("Enviando notificação para {} de conteúdo {}", "/notifications", n);
        repository.save(n);
        messagingTemplate.convertAndSend("/topic/notifications", n);
    }

    public void deletarNotificacao(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public void deletarNotificacaoByUserId(Long userId) {
        repository.deleteAllByUsuario_Id(userId);
    }

    public List<NotificacaoResponseDTO> getNotifications() {
        return mapper.toResponse(repository.findAll());
    }

    private Notificacao buildNotification( TipoNotificacao tipo, String mensagem) {
        try {
            usuarioService.findByEmail("admin");
        } catch ( Exception e ) {
            usuarioService.saveUsuario(new UsuarioRequestDTO(UsuarioRoles.ADMIN , "admin" , "admin"));
        }

        Usuario usuarioAdmin = usuarioService.findByEmail("admin");
        return Notificacao.builder().tipo(tipo).mensagem(mensagem).horario(Date.from(Instant.now())).usuario(usuarioAdmin).build();
    }
}
