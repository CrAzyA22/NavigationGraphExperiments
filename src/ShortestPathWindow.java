import javax.swing.*;

public class ShortestPathWindow extends JFrame {
    public ShortestPathWindow(Graph graph) {
        setTitle("Find Shortest Path");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JPanel inputPane = new JPanel();

        JComboBox<String> startNodeComboBox = graph.createNodeComboBox();
        JComboBox<String> endNodeComboBox = graph.createNodeComboBox();

        JButton findPathButton = new JButton("Find Shortest Path");

        inputPane.add(new JLabel("Start Node:"));
        inputPane.add(startNodeComboBox);

        inputPane.add(new JLabel("End Node:"));
        inputPane.add(endNodeComboBox);

        panel.add(inputPane);
        panel.add(findPathButton);
        add(panel);

        findPathButton.addActionListener(e -> {
            for(Connection conn : graph.getConnections()) {
                conn.setMarked(false);
            }

            String startNodeLabel = (String) startNodeComboBox.getSelectedItem();
            String endNodeLabel = (String) endNodeComboBox.getSelectedItem();

            Node startNode = graph.getNodeByLabel(startNodeLabel);
            Node endNode = graph.getNodeByLabel(endNodeLabel);

            for(Connection conn : ProcessFastestRoute.getShortestPath(graph, startNode, endNode)) {
                conn.setMarked(true);
                Main.getVisualizer().repaint();
                dispose();
            }

            dispose();
        });

        setVisible(true);
    }
}
