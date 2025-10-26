import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Graph implements Serializable {
    private List<Node> nodes;
    private List<Connection> connections;

    public Graph() {
        nodes = new ArrayList<>();
        connections = new ArrayList<>();
    }

    public void addNode(Node node) {
        nodes.add(node);
    }

    public void addConnection(Node from, Node to) {
        connections.add(new Connection(from, to));
    }

    public void removeConnection(Connection connection) {
        connections.remove(connection);
        Main.getVisualizer().repaint();
    }

    public void removeNode(Node node) {
        connections.removeIf(conn -> conn.getFrom().equals(node) || conn.getTo().equals(node));
        nodes.remove(node);

        Main.getVisualizer().repaint();
    }

    public List<Node> getNodes() {
        return nodes;
    }

    public List<Connection> getConnections() {
        return connections;
    }

    public Node getNodeAt(int x, int y) {
        for (Node node : nodes) {
            Point pos = node.getPosition();
            int dx = x - pos.x;
            int dy = y - pos.y;
            if (Math.sqrt(dx * dx + dy * dy) <= 20) {
                return node;
            }
        }
        return null;
    }

    public Node getNodeByLabel(String label) {
        for (Node node : nodes) {
            if (node.getLabel().equals(label)) {
                return node;
            }
        }
        return null;
    }

    public boolean hasConnection(Node from, Node to) {
        for (Connection conn : connections) {
            if ((conn.getFrom().equals(from) && conn.getTo().equals(to) ||
                 conn.getFrom().equals(to) && conn.getTo().equals(from))) {
                return true;
            }
        }
        return false;
    }

    public JComboBox<String> createNodeComboBox() {
        JComboBox<String> comboBox = new JComboBox<>();
        Graph graph = Main.getVisualizer().getGraph();

        for (Node node : graph.getNodes()) {
            comboBox.addItem(node.getLabel());
        }

        return comboBox;
    }
}