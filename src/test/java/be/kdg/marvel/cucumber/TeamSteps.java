package be.kdg.marvel.cucumber;

import be.kdg.marvel.power.HeroStats;
import be.kdg.marvel.power.Team;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TeamSteps {
    private final Map<String, HeroStats> roster = new HashMap<>();
    private Team team;

    @DataTableType
    public HeroStats heroStats(Map<String, String> row) {
        return new HeroStats(row.get("naam"), Integer.parseInt(row.get("kracht")));
    }

    @Given("de volgende helden")
    public void deVolgendeHelden(List<HeroStats> helden) {
        for (HeroStats held : helden) {
            roster.put(held.name(), held);
        }
    }

    @Given("er is een nieuw team")
    public void erIsEenNieuwTeam() {
        team = new Team();
    }

    @When("{string} sluit aan bij een team")
    public void sluitAanBijEenTeam(String naam) {
        HeroStats held = roster.get(naam);
        if (held == null) {
            throw new IllegalArgumentException("Onbekende held: " + naam);
        }
        team.join(held);
    }

    @Then("heeft het team {int} lid\\(en)")
    public void heeftHetTeamLidEn(int aantal) {
        assertEquals(aantal, team.size());
    }

    @And("is er een teamkracht van {int}")
    public void isErEenTeamkrachtVan(int verwacht) {
        assertEquals(verwacht, team.powerLevel().getValue());
    }
}
