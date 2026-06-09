package tunersguild.strategy.pcode;

import tunersguild.strategy.model.Strategy;

/**
 * Générateur de pseudo-code.
 */
public class PCodeGenerator {
    
    public PCodeGenerator() {
        // Constructeur
    }
    
    public String generate(Strategy strategy) {
        // Logique de génération de pseudo-code
        return "PCODE for: " + strategy.getName();
    }
}
