package tn.esprit.autoloc.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Aspect
@Component
public class RepositoryLogging {

    Logger logger = Logger.getLogger(getClass().getName());

    @Before("execution(public * tn.esprit.autoloc.repository.*.*(..))")
    public void logDebut(JoinPoint joinPoint) {
        logger.info("Début de la méthode " + joinPoint.getSignature().getName()
                + " de la classe " + joinPoint.getSignature().getDeclaringTypeName());
    }

    @After("execution(public * tn.esprit.autoloc.repository.*.*(..))")
    public void logFin(JoinPoint joinPoint) {
        logger.info("Fin de la méthode " + joinPoint.getSignature().getName()
                + " de la classe " + joinPoint.getSignature().getDeclaringTypeName());
    }
}
