package tunersguild.strategy;

import org.junit.Test;
import tunersguild.strategy.model.Strategy;

import static org.junit.Assert.*;

/**
 * Tests unitaires pour la classe Strategy.
 */
public class StrategyTest {
    
    @Test
    public void testStrategyCreation() {
        Strategy strategy = new Strategy("1", "Test Strategy", "A test strategy");
        
        assertEquals("1", strategy.getId());
        assertEquals("Test Strategy", strategy.getName());
        assertEquals("A test strategy", strategy.getDescription());
    }
}
