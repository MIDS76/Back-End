package conselho.api.aspect;
import conselho.api.model.entity.notification.TipoNotificacao;
import conselho.api.service.NotificacaoService;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@AllArgsConstructor
public class NotificationAspect extends AbstractAspect {

    private final NotificacaoService ntService;

    @AfterReturning("saveMethods()")
    public void notificacaoSave(JoinPoint joinPoint) {
        ntService.notificar(TipoNotificacao.CRIADO, "Criação de " + getEntidade(joinPoint) + " concluída com sucesso.");
    }

    @AfterThrowing("saveMethods()")
    public void notificacaoSaveError(JoinPoint joinPoint) {
        ntService.notificar(TipoNotificacao.CRIADO, "Criação de " + getEntidade(joinPoint) + " falhou.");
    }

    @AfterReturning("updateMethods() || patchMethods()")
    public void notificacaoUpdate(JoinPoint joinPoint) {
        ntService.notificar( TipoNotificacao.ATUALIZADO ,
                "Atualização de " + getEntidade(joinPoint) + " concluída com sucesso." );
    }

    @AfterThrowing("updateMethods() || patchMethods()")
    public void notificacaoUpdateError(JoinPoint joinPoint) {
        ntService.notificar( TipoNotificacao.ATUALIZADO ,
                "Atualização de " + getEntidade(joinPoint) + " falhou." );
    }

    @AfterReturning("deleteMethods()")
    public void notificacaoDelete(JoinPoint joinPoint) {
        ntService.notificar( TipoNotificacao.REMOVIDO, "Remoção de " + getEntidade(joinPoint) + " concluída com sucesso." );
    }

    @AfterThrowing("deleteMethods()")
    public void notificacaoDeleteError(JoinPoint joinPoint) {
        String mensagem = "Remoção de " + getEntidade(joinPoint) + " falhou.";
        ntService.notificar( TipoNotificacao.REMOVIDO, mensagem );
    }
}

