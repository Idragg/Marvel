package be.kdg.marvel;

import be.kdg.marvel.interfaces.Hero;
import be.kdg.marvel.log.MissionLog;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class HeroConsoleRunner implements CommandLineRunner {
    private final Hero hero;
    private final MissionLog log;

    public HeroConsoleRunner(@Qualifier("thor") Hero hero, MissionLog log) {
        this.hero = hero;
        this.log=log;
    }

    @Override
    public void run(String... args) throws Exception {
        hero.adventure();
    }
}
