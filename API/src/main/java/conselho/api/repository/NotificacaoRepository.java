package conselho.api.repository;

import conselho.api.model.entity.notification.Notificacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {
    void deleteAllByUsuario_Id(Long id);

}
