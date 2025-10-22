package conselho.api.service;

import conselho.api.model.entity.Log;
import conselho.api.model.entity.notification.TipoNotificacao;
import conselho.api.repository.LogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LogWriterService {

    private final LogRepository logRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void salvar(String mensagem, TipoNotificacao tipo) {
        Log log = Log.builder()
                .mensagem(mensagem)
                .acao(tipo)
                .dataCriacao(LocalDateTime.now())
                .build();
        logRepository.save(log);
    }
}
