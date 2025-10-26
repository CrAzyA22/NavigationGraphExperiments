import java.awt.*;
import java.util.*;
import java.util.List;

public class ProcessFastestRoute {
    public static List<Connection> getShortestPath(Graph graph, Node startNode, Node endNode) {
        if (!graph.getNodes().contains(startNode) || !graph.getNodes().contains(endNode)) {return new ArrayList<>();}
        if (startNode.equals(endNode)) {return new ArrayList<>();}

        Map<Node, Double> distances = new HashMap<>();
        Map<Node, Connection> previousEdge = new HashMap<>();
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingDouble(distances::get));

        for (Node node : graph.getNodes()) {distances.put(node, Double.MAX_VALUE);}

        distances.put(startNode, 0.0);
        pq.add(startNode);

        while (!pq.isEmpty()) {
            Node current = pq.poll();
            if (current.equals(endNode)) break;

            for (Connection edge : graph.getConnections()) {
                Node neighbor = null;
                double weight = 0.0;

                if (edge.getFrom().equals(current)) {
                    neighbor = edge.getTo();
                } else if (edge.getTo().equals(current)) {
                    neighbor = edge.getFrom();
                }

                if (neighbor != null) {
                    Point p1 = current.getPosition();
                    Point p2 = neighbor.getPosition();

                    weight = Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
                    double newDist = distances.get(current) + weight;

                    if (newDist < distances.get(neighbor)) {
                        distances.put(neighbor, newDist);
                        previousEdge.put(neighbor, edge);
                        pq.add(neighbor);
                    }
                }
            }
        }

        List<Connection> path = new ArrayList<>();

        Node current = endNode;
        while (current != null && !current.equals(startNode)) {
            Connection edge = previousEdge.get(current);
            if (edge == null) return new ArrayList<>();
            path.add(0, edge);
            current = edge.getFrom().equals(current) ? edge.getTo() : edge.getFrom();
        }
        return path;
    }
}
