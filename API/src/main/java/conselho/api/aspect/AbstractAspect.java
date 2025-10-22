package conselho.api.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Pointcut;

public abstract class AbstractAspect {

    @Pointcut("execution(* conselho.api.service.*.save*(..))")
    public void saveMethods(){}

    @Pointcut("execution(* conselho.api.service.*.update*(..))")
    public void updateMethods(){}

    @Pointcut("execution(* conselho.api.service.*.delete*(..))")
    public void deleteMethods(){}

    @Pointcut("execution(* conselho.api.service.*.get*(..))")
    public void getMethods(){}

    @Pointcut("execution(* conselho.api.service.*.patch*(..))")
    public void patchMethods(){}

    protected String getEntidade(JoinPoint joinPoint) {
        return joinPoint.getTarget().getClass().getSimpleName().split("Service")[0];
    }
}
