package tunersguild.strategy.dependency;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire des dépendances.
 */
public class DependencyManager {
    
    private List<String> dependencies;
    
    public DependencyManager() {
        this.dependencies = new ArrayList<>();
    }
    
    public void addDependency(String dependency) {
        dependencies.add(dependency);
    }
    
    public List<String> getDependencies() {
        return new ArrayList<>(dependencies);
    }
}
