import javax.swing.*;
import java.awt.*;

public class ViewConnectionsWindow extends JFrame {

    public ViewConnectionsWindow() {
        setTitle("View Connections");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JPanel buttonsPanel = new JPanel();

        JButton adjacendMatrixButton = new JButton("Show Adjacency Matrix");
        adjacendMatrixButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        buttonsPanel.add(adjacendMatrixButton);

        adjacendMatrixButton.addActionListener(e -> new AdjacencyMatrixWindow(Main.getVisualizer().getGraph()));

        JButton findShortestPathButton = new JButton("Find Shortest Path");
        findShortestPathButton.setAlignmentX(Component.RIGHT_ALIGNMENT);
        buttonsPanel.add(findShortestPathButton);

        findShortestPathButton.addActionListener(e -> new ShortestPathWindow(Main.getVisualizer().getGraph()));

        panel.add(buttonsPanel);

        panel.add(new JLabel("Connections:"));
        JScrollPane connectionsArea = createConnectionsPane();

        panel.add(connectionsArea);

        add(panel);

        setVisible(true);
    }

    private JScrollPane createConnectionsPane() {
        JPanel connectionsArea = new JPanel();
        Graph graph = Main.getVisualizer().getGraph();

        connectionsArea.setLayout(new BoxLayout(connectionsArea, BoxLayout.Y_AXIS));
        connectionsArea.setBorder(BorderFactory.createEmptyBorder());

        for (Connection conn : graph.getConnections()) {
            JPanel connPanel = getConnPanel(conn, graph, connectionsArea);
            connPanel.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2, true));

            connectionsArea.add(connPanel);
        }

        return new JScrollPane(connectionsArea);
    }

    private static JPanel getConnPanel(Connection conn, Graph graph, JPanel connectionsArea) {
        JPanel connPanel = new JPanel();
        JButton deleteButton = new JButton("Delete Connection");

        JLabel connLabel = new JLabel(conn.getFrom().getLabel() + " ↔ " + conn.getTo().getLabel());

        connLabel.setHorizontalAlignment(SwingConstants.LEFT);
        deleteButton.setHorizontalAlignment(SwingConstants.RIGHT);

        connPanel.add(connLabel);
        connPanel.add(deleteButton);

        deleteButton.addActionListener(e -> {
            graph.removeConnection(conn);

            connectionsArea.remove(connPanel);
            connectionsArea.revalidate();
            connectionsArea.repaint();
        });
        return connPanel;
    }
}
