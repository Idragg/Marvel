package be.kdg.marvel.missions;

import be.kdg.marvel.interfaces.Hero;
import be.kdg.marvel.interfaces.Mission;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ProtectMindStone implements Mission {
    private final String message;

    public ProtectMindStone(@Value("${mindstone.mission.message:No Mission Available}") String message) {
        this.message = message;
    }

    @Override
    public void accept(Hero hero) {
        System.out.printf("%s >> %s\n", hero.getClass().getSimpleName(), message);
    }
}
