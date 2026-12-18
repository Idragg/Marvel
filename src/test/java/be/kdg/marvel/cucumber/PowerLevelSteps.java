package be.kdg.marvel.cucumber;

import be.kdg.marvel.power.PowerLevel;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PowerLevelSteps {
    private PowerLevel powerLevel;

    @Given("er is een krachtniveau met een waarde {int}")
    public void erIsEenKrachtniveauMetEenWaarde(int krachtNiveau) {
        this.powerLevel = new PowerLevel(krachtNiveau);
    }

    @When("ik er een krachtniveau met waarde {int} bij optel")
    public void ikErEenKrachtniveauMetWaardeBijOptel(int powerLevel) {
        this.powerLevel.add(new PowerLevel(powerLevel));
    }

    @Then("is er een krachtniveau van {int}")
    public void isErEenKrachtniveauVan(int verwacht) {
        assertEquals(verwacht, powerLevel.getValue());
    }

    @When("ik er een krachtniveau met waarde {int} bij aftrek")
    public void ikErEenKrachtniveauMetWaardeBijAftrek(int powerLevel) {
        this.powerLevel.subtract(new PowerLevel(powerLevel));
    }
}
