package be.kdg.marvel.log;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
@Profile("json")
public class JsonMissionLog implements MissionLog {
    private final Path path;
    private final List<String> entries = new ArrayList<>();

    public JsonMissionLog(@Value("${mission.export.file:mission.json}") String path) {
        this.path = Path.of(path);
    }

    @Override
    public void record(String hero) {
        entries.add("{ \"hero\": \"" + hero + "\", \"time\": \"" + LocalDateTime.now().withNano(0) + "\" }");
    }

    @Override
    public void report() {
        String json = "[\n" + String.join(",\n", entries) + "\n]\n";

        try {
            Files.writeString(path, json);
            System.out.println("[JSON]" + entries.size() + " missions exported to " + path.toAbsolutePath());
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
