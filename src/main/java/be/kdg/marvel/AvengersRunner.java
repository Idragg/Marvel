package be.kdg.marvel;

import be.kdg.marvel.interfaces.Hero;
import be.kdg.marvel.log.MissionLog;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AvengersRunner implements CommandLineRunner {
    private final List<Hero> heroes;
    private final MissionLog log;

    public AvengersRunner(List<Hero> heroes, MissionLog log) {
        this.heroes = heroes;
        this.log=log;
    }

    @Override
    public void run(String... args) throws Exception {
        for (Hero hero : heroes) {
            hero.adventure();
            log.record(hero.getClass().getSimpleName());
            log.report();
        }

    }
}
