/**
 * ConceptCard.java
 * Represents a single concept card that players draw and apply to scenarios.
 */
public class ConceptCard {
    private final String name;
    private final String description;
    private final String applicabilityTag; // Tag for simple scoring/matching with scenarios

    /**
     * Constructs a new ConceptCard.
     * @param name The title of the concept (e.g., "Gravity").
     * @param description A brief explanation of the concept.
     * @param applicabilityTag A key tag used to match the card to relevant scenarios.
     */
    public ConceptCard(String name, String description, String applicabilityTag) {
        this.name = name;
        this.description = description;
        this.applicabilityTag = applicabilityTag;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getApplicabilityTag() {
        return applicabilityTag;
    }

    @Override
    public String toString() {
        return "ConceptCard{" +
                "name='" + name + '\'' +
                ", tag='" + applicabilityTag + '\'' +
                '}';
    }
}
