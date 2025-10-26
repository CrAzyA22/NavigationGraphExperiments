import javax.swing.*;
import java.awt.*;

public class CreateNodeWindow extends JFrame {
    private JTextField nodeNameField;
    private JComboBox<String> colorComboBox;
    private JButton createNodeButton;


    public CreateNodeWindow() {
        nodeNameField = new JTextField(15);
        colorComboBox = colorComboBox();

        createNodeButton = new JButton("Create Node");

        setTitle("Create Node");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        // Add components for node creation here
        JPanel panel = new JPanel();
        panel.add(new JLabel("Node Name: "));
        panel.add(nodeNameField);

        panel.add(new JLabel("Node Color: "));
        panel.add(colorComboBox);
        panel.add(createNodeButton);

        createNodeButton.addActionListener(e -> {
            String nodeName = nodeNameField.getText().trim();
            Color nodeColor = getSelectedColor();
            if (!nodeName.isEmpty()) {
                Main.getVisualizer().addNewNode(nodeName, nodeColor);

                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Node name cannot be empty.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        add(panel);

        setVisible(true);
    }

    private JComboBox<String> colorComboBox(){
        return new JComboBox<>(new String[] { "Red", "Green", "Blue", "Yellow", "Cyan" });
    }

    private Color getSelectedColor() {
        String colorName = (String) colorComboBox.getSelectedItem();
        assert colorName != null;
        return switch (colorName) {
            case "Red" -> Color.RED;
            case "Green" -> Color.GREEN;
            case "Cyan" -> Color.CYAN;
            case "Yellow" -> Color.YELLOW;
            default -> Color.BLUE;
        };
    }
}
