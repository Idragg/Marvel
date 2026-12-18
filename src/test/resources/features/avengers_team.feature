Feature: Een Avenger-team samenstellen
  Helden sluiten zich aan bij een team en hun kracht teld op

  Background:
    Given de volgende helden
      | naam            | kracht |
      | Iron Man        | 80     |
      | Thor            | 95     |
      | Captain America | 70     |

  Scenario: Een team met 2 helden
    Given er is een nieuw team
    When "Iron Man" sluit aan bij een team
    And "Thor" sluit aan bij een team
    Then heeft het team 2 lid(en)
    And is er een teamkracht van 175

  Scenario: Een team met 3 helden
    Given er is een nieuw team
    When "Iron Man" sluit aan bij een team
    And "Thor" sluit aan bij een team
    And "Captain America" sluit aan bij een team
    Then heeft het team 3 lid(en)
    And is er een teamkracht van 175

  Scenario: Een held sluit 1 keer aan
    Given er is een nieuw team
    When "Thor" sluit aan bij een team
    And "Thor" sluit aan bij een team
    Then heeft het team 1 lid(en)
    And is er een teamkracht van 95

  Scenario: Een held sluit 1 keer aan
    Given er is een nieuw team
    When "Thors" sluit aan bij een team
    Then heeft het team 1 lid(en)
    And is er een teamkracht van 95