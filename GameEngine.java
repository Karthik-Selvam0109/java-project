import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * GameEngine.java
 * The main class that implements the Conceptual Game logic, state machine,
 * and console interface (as per the CGB1201 project requirements).
 */
public class GameEngine {

    // --- State Machine Definition (from Proposed Architecture) ---
    private enum GameState {
        INITIALIZED, // Triggered by initGame(). One-time setup.
        READY,       // Triggered by newGame(). Per-game setup. Waiting for start.
        PLAYING,     // Triggered by startGame(). Main game loop is active.
        PAUSED,      // Triggered by pauseGame() (optional).
        GAMEOVER,    // Triggered by stopGame() (game end condition met).
        DESTROYED,   // Triggered by destroyGame(). Cleanup and final termination.
        END          // Final termination point.
    }

    private GameState currentState;
    private final Scanner scanner;
    private CardDeck deck;
    private final List<Player> players;
    private final int HAND_SIZE = 3;
    private final int TOTAL_ROUNDS = 3;

    public GameEngine() {
        this.scanner = new Scanner(System.in);
        this.players = new ArrayList<>();
        // Initial state
        this.currentState = GameState.INITIALIZED;
    }

    /**
     * The main execution method.
     * Implements the game's lifecycle according to the state machine.
     */
    public void run() {
        initGame();
        
        while (currentState != GameState.END) {
            switch (currentState) {
                case INITIALIZED:
                    // Should immediately transition to READY if init is successful
                    System.out.println("----------------------------------------");
                    System.out.println("CONCEPTUAL GAME PROTOTYPE - (INITIALIZED)");
                    System.out.println("----------------------------------------");
                    newGame();
                    break;

                case READY:
                    System.out.println("\n[GAME READY]");
                    System.out.println("Press ENTER to START the game...");
                    scanner.nextLine();
                    startGame();
                    break;

                case PLAYING:
                    runGameLoop();
                    break;

                case GAMEOVER:
                    displayResults();
                    System.out.println("\n[GAME OVER] Do you want to play again? (y/n)");
                    String choice = scanner.nextLine().trim().toLowerCase();
                    if (choice.equals("y")) {
                        newGame(); // Go back to READY
                    } else {
                        destroyGame(); // Transition to DESTROYED
                    }
                    break;
                
                case PAUSED:
                    // Pause functionality is simulated here but not fully integrated into loop for simplicity
                    // In a real game, this would pause the game loop's timer/thread.
                    System.out.println("\n[GAME PAUSED] Press ENTER to RESUME...");
                    scanner.nextLine();
                    resumeGame();
                    break;

                case DESTROYED:
                    System.out.println("\n[CLEANUP] Freeing resources...");
                    // Any final cleanup code goes here
                    currentState = GameState.END; // Final termination
                    break;
                
                default:
                    // Should not happen, but safe transition to end
                    currentState = GameState.END;
            }
        }
        
        System.out.println("Game session terminated. Thank you for playing!");
        scanner.close(); // Important: Close the scanner when exiting the application
    }

    // --- State Transition Methods ---

    /**
     * 1. INITIALIZED State: One-time setup tasks.
     * Loads assets, sets up environment (e.g., initializes CardDeck).
     */
    private void initGame() {
        System.out.println("[INIT] Performing one-time initialization...");
        this.deck = new CardDeck();
        setupPlayers(); // Get player names once
        currentState = GameState.READY;
    }

    /**
     * 2. READY State: Per-game initialization tasks.
     * Resets scores, deals cards.
     */
    private void newGame() {
        System.out.println("\n[NEW GAME] Resetting scores and dealing hands...");
        List<ConceptCard> discarded = new ArrayList<>();
        
        // Reset player state
        for (Player player : players) {
            discarded.addAll(player.getHand()); // Collect old hand
            player.clearHand();
            player.addScore(-player.getScore()); // Reset score to 0
        }
        
        // Reset deck with discarded cards and shuffle
        deck.resetDeck(discarded);

        // Deal new hands
        for (Player player : players) {
            for (int i = 0; i < HAND_SIZE; i++) {
                player.addCardToHand(deck.drawCard());
            }
        }
        currentState = GameState.READY;
    }

    /**
     * 3. PLAYING State: Starts the main game loop.
     */
    private void startGame() {
        System.out.println("\n--- GAME STARTED ---");
        currentState = GameState.PLAYING;
    }
    
    /**
     * 4. PAUSED State: Halts gameplay temporarily.
     */
    private void pauseGame() {
        currentState = GameState.PAUSED;
    }
    
    /**
     * Resumes the game from the PAUSED state.
     */
    private void resumeGame() {
        currentState = GameState.PLAYING;
        System.out.println("[RESUMED] Back to PLAYING.");
    }

    /**
     * 5. GAMEOVER State: Ends the game (either by win condition or user choice).
     */
    private void stopGame() {
        currentState = GameState.GAMEOVER;
    }
    
    /**
     * 6. DESTROYED State: Final cleanup before termination.
     */
    private void destroyGame() {
        currentState = GameState.DESTROYED;
    }

    // --- Core Game Logic ---

    /**
     * The main game loop for the PLAYING state.
     */
    private void runGameLoop() {
        for (int round = 1; round <= TOTAL_ROUNDS; round++) {
            System.out.println("\n========================================");
            System.out.printf("          ROUND %d of %d%n", round, TOTAL_ROUNDS);
            System.out.println("========================================");
            
            Scenario currentScenario = deck.getRandomScenario();
            if (currentScenario == null) {
                System.out.println("Error: No scenarios available. Ending game.");
                stopGame();
                return;
            }

            System.out.println("\n-- SCENARIO --");
            System.out.println(currentScenario.getPrompt());
            System.out.println("----------------");

            for (Player player : players) {
                if (currentState != GameState.PLAYING) return; // Check if paused/stopped
                
                processPlayerTurn(player, currentScenario);
                
                // Optional pause after each turn
                // System.out.println("\nPress ENTER for next player/round...");
                // scanner.nextLine(); 
            }
        }
        
        stopGame(); // Transition to GAMEOVER after all rounds
    }

    /**
     * Handles a single player's turn: showing hand, getting input, scoring.
     * @param player The current player.
     * @param scenario The active scenario.
     */
    private void processPlayerTurn(Player player, Scenario scenario) {
        System.out.printf("\n%s's Turn (Score: %d):%n", player.getName(), player.getScore());
        
        // Display Hand
        System.out.println("Your Hand:");
        for (int i = 0; i < player.getHand().size(); i++) {
            ConceptCard card = player.getHand().get(i);
            System.out.printf("  [%d] %s: %s%n", i + 1, card.getName(), card.getDescription());
        }

        // Get Input
        System.out.printf("Choose a card number (1-%d) to apply to the scenario: ", player.getHand().size());
        int selection = -1;
        while (selection < 1 || selection > player.getHand().size()) {
            try {
                selection = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
        
        ConceptCard playedCard = player.playCard(selection - 1); // Play the card (removes it from hand)
        
        // Scoring Logic (simplified: check if card tag matches scenario tag)
        if (playedCard != null) {
            System.out.printf("\n%s applied the concept: %s%n", player.getName(), playedCard.getName());
            
            if (playedCard.getApplicabilityTag().equals(scenario.getRequiredConceptTag())) {
                player.addScore(10);
                System.out.println(">>> CORRECT! This concept is a great fit. +10 points!");
            } else {
                player.addScore(1); // Give 1 point for participation
                System.out.printf(">>> Insightful, but not the best fit. (Expected Tag: %s). +1 point.%n", scenario.getRequiredConceptTag());
            }
            
            // Draw a new card to replace the played one
            ConceptCard newCard = deck.drawCard();
            player.addCardToHand(newCard);
            System.out.printf("New card drawn: %s%n", (newCard != null ? newCard.getName() : "None (Deck Empty)"));
        }
    }
    
    /**
     * Gathers initial player names.
     */
    private void setupPlayers() {
        System.out.print("Enter the number of players (1-4): ");
        int numPlayers = 0;
        while (numPlayers < 1 || numPlayers > 4) {
             try {
                numPlayers = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                // Ignore and re-prompt
            }
        }
        
        for (int i = 0; i < numPlayers; i++) {
            System.out.printf("Enter name for Player %d: ", i + 1);
            players.add(new Player(scanner.nextLine().trim()));
        }
    }

    /**
     * Displays the final scores.
     */
    private void displayResults() {
        System.out.println("\n----------------------------------------");
        System.out.println("            GAME RESULTS");
        System.out.println("----------------------------------------");
        
        // Simple sort to find the winner
        players.sort((p1, p2) -> Integer.compare(p2.getScore(), p1.getScore()));
        
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            System.out.printf("%d. %s: %d points %s%n", 
                i + 1, p.getName(), p.getScore(), (i == 0 ? " (WINNER!)" : ""));
        }
        System.out.println("----------------------------------------");
    }

    /**
     * Main method to run the application.
     */
    public static void main(String[] args) {
        new GameEngine().run();
    }
}
