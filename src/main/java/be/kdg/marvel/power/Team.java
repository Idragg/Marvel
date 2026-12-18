package be.kdg.marvel.power;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<HeroStats> heroStats = new ArrayList<>();

    public void join(HeroStats hero) {
        if (!this.heroStats.contains(hero)) {
            heroStats.add(hero);
        }
    }

    public int size(){
        return this.heroStats.size();
    }

    public PowerLevel powerLevel(){
        PowerLevel total = new PowerLevel(0);

        for (HeroStats heroStat : heroStats) {
            total.add(new PowerLevel(heroStat.powerLevel()));
        }
        return total;
    }
}
