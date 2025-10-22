package conselho.api.controller;

import conselho.api.model.dto.response.NotificacaoResponseDTO;
import conselho.api.service.NotificacaoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/notificacoes")
public class NotificacaoController {
    private final NotificacaoService notificationService;

    @GetMapping("/todas")
    public ResponseEntity<List<NotificacaoResponseDTO>> getNotificacoes() {
        return new ResponseEntity<>(  notificationService.getNotifications(), HttpStatus.OK);
    }

    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<Void> deleteNotificacao(@PathVariable Long id) {
        notificationService.deletarNotificacao(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/deletar-todas/{usuario-id}")
    public ResponseEntity<Void> deleteAllNotifications( @PathVariable("usuario-id") Long usuarioId) {
        notificationService.deletarNotificacaoByUserId( usuarioId );
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}



