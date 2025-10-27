/**
 * Scenario.java
 * Represents a problem or situation that requires a concept to solve or explain.
 */
public class Scenario {
    private final String prompt;
    private final String requiredConceptTag; // The tag that scores points for this scenario

    /**
     * Constructs a new Scenario.
     * @param prompt The situation description presented to the player.
     * @param requiredConceptTag The tag of the ConceptCard that is considered a "good fit" for scoring.
     */
    public Scenario(String prompt, String requiredConceptTag) {
        this.prompt = prompt;
        this.requiredConceptTag = requiredConceptTag;
    }

    public String getPrompt() {
        return prompt;
    }

    public String getRequiredConceptTag() {
        return requiredConceptTag;
    }
}
