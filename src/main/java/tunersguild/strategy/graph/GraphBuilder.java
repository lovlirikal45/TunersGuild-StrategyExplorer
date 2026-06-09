package tunersguild.strategy.graph;

import java.util.HashMap;
import java.util.Map;

/**
 * Constructeur de graphes.
 */
public class GraphBuilder {
    
    private Map<String, Node> nodes;
    
    public GraphBuilder() {
        this.nodes = new HashMap<>();
    }
    
    public void addNode(String id, String label) {
        nodes.put(id, new Node(id, label));
    }
    
    public Node getNode(String id) {
        return nodes.get(id);
    }
    
    /**
     * Classe interne pour représenter un nœud.
     */
    public static class Node {
        private String id;
        private String label;
        
        public Node(String id, String label) {
            this.id = id;
            this.label = label;
        }
        
        public String getId() {
            return id;
        }
        
        public String getLabel() {
            return label;
        }
    }
}
