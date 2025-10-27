import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * CardDeck.java
 * Manages the collection of ConceptCards and handles drawing/shuffling.
 */
public class CardDeck {
    private final List<ConceptCard> deck;
    private final List<Scenario> scenarios;
    private final Random random;

    public CardDeck() {
        this.deck = new ArrayList<>();
        this.scenarios = new ArrayList<>();
        this.random = new Random();
        initializeConcepts();
        initializeScenarios();
        shuffleDeck();
    }

    /**
     * Populates the deck with initial ConceptCards.
     * This is where the core game concepts are defined.
     */
    private void initializeConcepts() {
        deck.add(new ConceptCard("Supply & Demand", "The relationship between product availability and consumer desire.", "ECONOMICS"));
        deck.add(new ConceptCard("Quantum Entanglement", "Two particles linked such that measuring one instantly affects the other.", "PHYSICS"));
        deck.add(new ConceptCard("Natural Selection", "Survival and reproduction of organisms best adapted to the environment.", "BIOLOGY"));
        deck.add(new ConceptCard("Cognitive Bias", "Systematic pattern of deviation from norm or rationality in judgment.", "PSYCHOLOGY"));
        deck.add(new ConceptCard("Recursion", "A function calling itself.", "PROGRAMMING"));
        deck.add(new ConceptCard("Polymorphism", "The ability of an object to take on many forms.", "PROGRAMMING"));
        deck.add(new ConceptCard("Incentive Theory", "People are motivated by rewards or avoidance of punishment.", "ECONOMICS"));
        deck.add(new ConceptCard("Black Hole", "A region of spacetime where gravity is so strong nothing can escape.", "PHYSICS"));
        deck.add(new ConceptCard("Mitosis", "Cell division resulting in two identical daughter cells.", "BIOLOGY"));
    }

    /**
     * Populates the list of scenarios.
     * The requiredConceptTag must match the tag on the appropriate ConceptCard.
     */
    private void initializeScenarios() {
        scenarios.add(new Scenario("The price of oranges spikes after a regional frost destroys 80% of the crop.", "ECONOMICS"));
        scenarios.add(new Scenario("A programmer writes a method to calculate factorials by calling itself.", "PROGRAMMING"));
        scenarios.add(new Scenario("A species of moth gradually changes color to blend into soot-covered trees.", "BIOLOGY"));
        scenarios.add(new Scenario("A traveler is stuck in traffic and observes that time seems to slow down near a massive star.", "PHYSICS"));
        scenarios.add(new Scenario("A person overestimates the probability of an event because they saw a dramatic news report about it.", "PSYCHOLOGY"));
    }

    /**
     * Shuffles the deck of concept cards.
     */
    public void shuffleDeck() {
        Collections.shuffle(deck);
    }

    /**
     * Draws a card from the top of the deck.
     * @return The drawn ConceptCard, or null if the deck is empty.
     */
    public ConceptCard drawCard() {
        if (!deck.isEmpty()) {
            return deck.remove(0);
        }
        return null;
    }

    /**
     * Returns a scenario randomly chosen from the list without removing it.
     * @return A random Scenario.
     */
    public Scenario getRandomScenario() {
        if (scenarios.isEmpty()) {
            return null;
        }
        int index = random.nextInt(scenarios.size());
        return scenarios.get(index);
    }

    /**
     * Adds cards back to the deck and shuffles for the next game.
     * @param discardedCards The list of cards to return to the deck.
     */
    public void resetDeck(List<ConceptCard> discardedCards) {
        deck.addAll(discardedCards);
        shuffleDeck();
    }
}
