package be.kdg.marvel.interfaces;

import org.springframework.stereotype.Component;

@Component
public interface Mission {
    void accept(Hero hero);
}
