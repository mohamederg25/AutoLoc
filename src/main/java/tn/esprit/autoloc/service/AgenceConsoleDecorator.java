package tn.esprit.autoloc.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary
public class AgenceConsoleDecorator extends AgenceServiceDecorator {

    public AgenceConsoleDecorator(@Qualifier("agenceServiceImpl") IAgenceService agenceService) {
        super(agenceService);
    }
}
