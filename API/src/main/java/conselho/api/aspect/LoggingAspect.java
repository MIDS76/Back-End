package conselho.api.aspect;

import conselho.api.model.entity.notification.TipoNotificacao;
import conselho.api.service.LogWriterService;
import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@AllArgsConstructor

public class LoggingAspect extends AbstractAspect {

    private final LogWriterService logWriterService;

    @Before("saveMethods()")
    public void logBeforeSave(JoinPoint joinPoint) {
        String mensagem = "Criando a entidade " + getEntidade(joinPoint) +
                " com dados: " + joinPoint.getArgs()[0];
        logWriterService.salvar(mensagem, TipoNotificacao.CRIADO);
    }

    @AfterReturning("saveMethods()")
    public void logAfterSave(JoinPoint joinPoint) {
        String mensagem = "Ação de " + joinPoint.getSignature().getName() + " concluída.";
        logWriterService.salvar(mensagem, TipoNotificacao.CRIADO);
    }

    @AfterThrowing("saveMethods()")
    public void logErrorSave(JoinPoint joinPoint) {
        String mensagem = "Erro ao executar " + joinPoint.getSignature().getName();
        logWriterService.salvar(mensagem, TipoNotificacao.CRIADO);
    }

    @Before("updateMethods() || patchMethods()")
    public void logBeforeUpdate(JoinPoint joinPoint) {
        TipoNotificacao tipo = joinPoint.getSignature().getName().contains("patch")
                ? TipoNotificacao.PARTE_ATUALIZADA
                : TipoNotificacao.ATUALIZADO;

        String mensagem = "Atualizando entidade " + getEntidade(joinPoint) +
                " com dados: " + joinPoint.getArgs()[0];
        logWriterService.salvar(mensagem, tipo);
    }

    @AfterReturning("updateMethods() || patchMethods()")
    public void logAfterUpdate(JoinPoint joinPoint) {
        TipoNotificacao tipo = joinPoint.getSignature().getName().contains("patch")
                ? TipoNotificacao.PARTE_ATUALIZADA
                : TipoNotificacao.ATUALIZADO;

        String mensagem = "Ação de " + joinPoint.getSignature().getName() + " concluída.";
        logWriterService.salvar(mensagem, tipo);
    }

    @AfterThrowing("updateMethods() || patchMethods()")
    public void logErrorUpdate(JoinPoint joinPoint) {
        String mensagem = "Erro ao atualizar: " + joinPoint.getSignature().getName();
        logWriterService.salvar(mensagem, TipoNotificacao.ATUALIZADO);
    }

    @Before("deleteMethods()")
    public void logBeforeDelete(JoinPoint joinPoint) {
        String mensagem = "Deletando " + getEntidade(joinPoint) +
                " com identificador: " + joinPoint.getArgs()[0];
        logWriterService.salvar(mensagem, TipoNotificacao.REMOVIDO);
    }

    @AfterReturning("deleteMethods()")
    public void logAfterDelete(JoinPoint joinPoint) {
        String mensagem = "Ação de " + joinPoint.getSignature().getName() + " concluída com sucesso.";
        logWriterService.salvar(mensagem, TipoNotificacao.REMOVIDO);
    }

    @AfterThrowing("deleteMethods()")
    public void logErrorDelete(JoinPoint joinPoint) {
        String mensagem = "Erro ao deletar: " + joinPoint.getSignature().getName();
        logWriterService.salvar(mensagem, TipoNotificacao.REMOVIDO);
    }
}
