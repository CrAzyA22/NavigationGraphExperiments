import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class Visualizer extends JFrame implements Runnable{
    private Graph graph;
    private GraphPanel panel;
    private JButton addNodeButton;
    private JButton addConnectionButton;
    private JButton viewConnectionsButton;

    private JButton saveButton;
    private JButton loadButton;

    public Visualizer(){
        graph = new Graph();
        panel = new GraphPanel(graph);

        setTitle("Stupid little navigator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(panel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new FlowLayout());

        addNodeButton = new JButton("Add Node");
        addConnectionButton = new JButton("Add Connection");
        viewConnectionsButton = new JButton("View Connections");

        saveButton = new JButton("Save Graph");
        loadButton = new JButton("Load Graph");

        addNodeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CreateNodeWindow();
            }
        });

        addConnectionButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CreateConnectionWindow();
            }
        });

        viewConnectionsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ViewConnectionsWindow();
            }
        });

        controlPanel.add(addNodeButton);
        controlPanel.add(addConnectionButton);
        controlPanel.add(viewConnectionsButton);

        add(controlPanel, BorderLayout.SOUTH);

        setSize(800, 600);
        setVisible(true);
    }

    public void addNewNode(String nodeName, Color nodeColor) {
        Node newNode = new Node(nodeName, 100 + graph.getNodes().size() * 50, 100, nodeColor);
        graph.addNode(newNode);
        panel.repaint();
    }

    public Graph getGraph() {return graph;}

    @Override
    public void run() {}
}
