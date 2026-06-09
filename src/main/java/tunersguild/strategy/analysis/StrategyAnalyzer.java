package tunersguild.strategy.analysis;

import tunersguild.strategy.model.Strategy;

/**
 * Analyseur de stratégies.
 */
public class StrategyAnalyzer {
    
    public StrategyAnalyzer() {
        // Constructeur
    }
    
    public void analyze(Strategy strategy) {
        // Logique d'analyse
        System.out.println("Analyzing strategy: " + strategy.getName());
    }
}
