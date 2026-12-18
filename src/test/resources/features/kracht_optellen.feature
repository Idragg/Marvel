Feature: krachtniveau optellen
  De krachtniveaus van Avengers worden samengeteld tot een teamkracht

  Scenario: Twee helden versterken elkaar
    Given er is een krachtniveau met een waarde 100
    When ik er een krachtniveau met waarde 95 bij optel
    Then is er een krachtniveau van 195

  Scenario: Thanos brengt schade toe
    Given er is een krachtniveau met een waarde 100
    When ik er een krachtniveau met waarde -30 bij optel
    Then is er een krachtniveau van 70

  Scenario: Thanos brengt schade toe
    Given er is een krachtniveau met een waarde 100
    When ik er een krachtniveau met waarde 10 bij aftrek
    Then is er een krachtniveau van 90