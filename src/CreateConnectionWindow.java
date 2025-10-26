import javax.swing.*;

public class CreateConnectionWindow extends JFrame {
    private JComboBox<String> fromNodeCombo;
    private JComboBox<String> toNodeCombo;
    private JButton createConnectionButton;

    public CreateConnectionWindow() {
        Graph graph = Main.getVisualizer().getGraph();

        fromNodeCombo = graph.createNodeComboBox();
        toNodeCombo = graph.createNodeComboBox();
        createConnectionButton = new JButton("Create Connection");

        setTitle("Create Connection");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.add(new JLabel("From:"));
        panel.add(fromNodeCombo);
        panel.add(new JLabel("To:"));
        panel.add(toNodeCombo);
        panel.add(createConnectionButton);

        createConnectionButton.addActionListener(e -> {
            String fromLabel = (String) fromNodeCombo.getSelectedItem();
            String toLabel = (String) toNodeCombo.getSelectedItem();

            Node fromNode = graph.getNodeByLabel(fromLabel);
            Node toNode = graph.getNodeByLabel(toLabel);

            if (fromNode != null && toNode != null && !fromNode.equals(toNode) && !graph.hasConnection(fromNode, toNode)) {
                graph.addConnection(fromNode, toNode);
                Main.getVisualizer().repaint();
                dispose();
            }
        });

        add(panel);

        setVisible(true);
    }
}
