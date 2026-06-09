package tunersguild.strategy.impact;

import tunersguild.strategy.model.Strategy;

/**
 * Analyseur d'impact des stratégies.
 */
public class ImpactAnalyzer {
    
    public ImpactAnalyzer() {
        // Constructeur
    }
    
    public String analyzeImpact(Strategy strategy) {
        // Logique d'analyse d'impact
        return "Impact analysis for: " + strategy.getName();
    }
}
