package be.kdg.marvel.log;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("mem")
public class InMemoryMissionLog implements MissionLog {
    private List<String> entries = new ArrayList<>();

    @Override
    public void record(String hero) {
        entries.add(LocalTime.now().withNano(0) + " " + hero);
    }

    @Override
    public void report() {
        System.out.println("[mem] " + entries.size() + " missions saved in memory.");
        entries.forEach(entry -> System.out.println(" " + entry));
    }
}
