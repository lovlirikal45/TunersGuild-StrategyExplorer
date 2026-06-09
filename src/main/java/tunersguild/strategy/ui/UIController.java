package tunersguild.strategy.ui;

/**
 * Contrôleur principal de l'interface utilisateur.
 */
public class UIController {
    
    public UIController() {
        // Constructeur
    }
    
    public void displayMenu() {
        System.out.println("=== TunersGuild Strategy Explorer ===");
        System.out.println("1. Analyze Strategy");
        System.out.println("2. Generate PCode");
        System.out.println("3. View Dependencies");
        System.out.println("4. Exit");
    }
}
