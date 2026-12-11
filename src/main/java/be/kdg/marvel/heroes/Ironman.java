package be.kdg.marvel.heroes;

import be.kdg.marvel.interfaces.Hero;
import be.kdg.marvel.interfaces.Mission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Ironman implements Hero {
    private Mission mission;

    @Autowired
    public Ironman(@Qualifier("defeatThanos") Mission mission) {
        this.mission = mission;
    }

    @Override
    public void adventure() {
        mission.accept(this);
    }
}
