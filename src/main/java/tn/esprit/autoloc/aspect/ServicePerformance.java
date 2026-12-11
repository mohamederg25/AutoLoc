package tn.esprit.autoloc.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.logging.Level;
import java.util.logging.Logger;

@Aspect
@Component
public class ServicePerformance {

    Logger logger = Logger.getLogger(getClass().getName());

    @Around("execution(public * tn.esprit.autoloc.service.*.*(..))")
    public Object calculerTemps(ProceedingJoinPoint joinPoint) throws Throwable {
        long debut = System.currentTimeMillis();
        Object resultat = joinPoint.proceed();
        long temps = System.currentTimeMillis() - debut;
        logger.log(Level.INFO, "Temps d''exécution de la méthode {0} de la classe {1} : {2} ms",
                new Object[]{joinPoint.getSignature().getName(), joinPoint.getSignature().getDeclaringTypeName(), temps});
        return resultat;
    }
}
