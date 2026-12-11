package tn.esprit.autoloc.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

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
        logger.info("Temps d'exécution de la méthode " + joinPoint.getSignature().getName()
                + " de la classe " + joinPoint.getSignature().getDeclaringTypeName() + " : " + temps + " ms");
        return resultat;
    }
}
