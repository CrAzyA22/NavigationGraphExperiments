import javax.swing.*;
import java.awt.*;

public class AdjacencyMatrixWindow extends JFrame {
    public AdjacencyMatrixWindow(Graph graph) {
        setTitle("Adjacency Matrix");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columnNames = new String[graph.getNodes().size() + 1];
        columnNames[0] = "";
        for (int i = 0; i < graph.getNodes().size(); i++) {
            columnNames[i + 1] = graph.getNodes().get(i).getLabel();
        }

        String[][] data = new String[graph.getNodes().size()][graph.getNodes().size() + 1];
        for (int i = 0; i < graph.getNodes().size(); i++) {
            data[i][0] = graph.getNodes().get(i).getLabel();
            for (int j = 0; j < graph.getNodes().size(); j++) {
                Node current = graph.getNodes().get(i);
                Node neighbor = graph.getNodes().get(j);

                Point p1 = current.getPosition();
                Point p2 = neighbor.getPosition();
                double weight = Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));

                data[i][j + 1] = graph.hasConnection(graph.getNodes().get(i), graph.getNodes().get(j)) ? "" + Math.round(weight) : "0";
            }
        }

        JTable table = new JTable(data, columnNames);
        table.setEnabled(false);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        setVisible(true);
    }
}
