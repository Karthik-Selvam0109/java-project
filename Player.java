import java.util.ArrayList;
import java.util.List;

/**
 * Player.java
 * Manages a player's hand of cards, score, and identity.
 */
public class Player {
    private final String name;
    private int score;
    private List<ConceptCard> hand;

    /**
     * Constructs a new Player.
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
        this.score = 0;
        this.hand = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public List<ConceptCard> getHand() {
        return hand;
    }

    /**
     * Adds a card to the player's hand.
     * @param card The ConceptCard to add.
     */
    public void addCardToHand(ConceptCard card) {
        if (card != null) {
            hand.add(card);
        }
    }

    /**
     * Removes a card from the player's hand after it has been played.
     * @param cardIndex The index of the card to remove.
     * @return The removed card, or null if the index is invalid.
     */
    public ConceptCard playCard(int cardIndex) {
        if (cardIndex >= 0 && cardIndex < hand.size()) {
            return hand.remove(cardIndex);
        }
        return null;
    }

    /**
     * Updates the player's score.
     * @param points The number of points to add.
     */
    public void addScore(int points) {
        this.score += points;
    }

    /**
     * Clears the player's hand for a new game.
     */
    public void clearHand() {
        hand.clear();
    }
}
