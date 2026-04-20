package treasurehunt;

import java.util.*;

public class PathFinder {
    
    public static class PathResult {
        public List<Node> path;
        public double totalDistance;
        public Node predecessor;

        public PathResult(List<Node> path, double totalDistance, Node predecessor) {
            this.path = path;
            this.totalDistance = totalDistance;
            this.predecessor = predecessor;
        }
    }
    
    private static class NodeDistance {
        Node node;
        double distance;
        public NodeDistance(Node n, double d) { this.node = n; this.distance = d; }
    }

    public static PathResult findShortestPath(Graph graph, Node source, Node destination) {
        Map<Node, Double> distances = new HashMap<>();
        Map<Node, Node> predecessors = new HashMap<>();
        
        for (Node node : graph.getNodes()) {
            distances.put(node, Double.POSITIVE_INFINITY);
        }
        distances.put(source, 0.0);

        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingDouble(nd -> nd.distance));
        pq.add(new NodeDistance(source, 0.0));
        
        Set<Node> visited = new HashSet<>();

        while (!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            Node u = current.node;
            
            if (visited.contains(u)) continue;
            visited.add(u);
            
            if (u == destination) break; // Optimization

            for (Edge e : graph.getEdges()) {
                if (e.getSource() == u) {
                    Node v = e.getTarget();
                    double weight = e.getWeight();
                    if (!visited.contains(v) && distances.get(u) + weight < distances.get(v)) {
                        distances.put(v, distances.get(u) + weight);
                        predecessors.put(v, u);
                        pq.add(new NodeDistance(v, distances.get(v)));
                    }
                }
            }
        }

        if (distances.get(destination) == Double.POSITIVE_INFINITY) {
            return null; // No path found
        }
        
        List<Node> path = new ArrayList<>();
        Node current = destination;
        
        Node predToDest = predecessors.get(destination);
        
        while (current != null) {
            path.add(0, current);
            current = predecessors.get(current);
        }
        
        double totalDistance = distances.get(destination);
        return new PathResult(path, totalDistance, predToDest);
    }
}
