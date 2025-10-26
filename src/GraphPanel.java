import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GraphPanel extends JPanel {
    private Graph graph;
    private Node selectedNode;
    private Point dragOffset;

    public GraphPanel(Graph graph) {
        this.graph = graph;
        this.dragOffset = new Point();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selectedNode = graph.getNodeAt(e.getX(), e.getY());
                if (selectedNode != null) {
                    if(e.getButton() == MouseEvent.BUTTON1) dragOffset.setLocation(e.getX() - selectedNode.getPosition().x, e.getY() - selectedNode.getPosition().y);
                    else if(e.getButton() == MouseEvent.BUTTON3) {
                        showPopupMenu(e);
                    }
                }
            }
            @Override
            public void mouseReleased(MouseEvent e) {
                selectedNode = null;
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (selectedNode != null) {
                    selectedNode.setPosition(e.getX() - dragOffset.x, e.getY() - dragOffset.y);
                    repaint();
                }
            }
        });
    }

    private void showPopupMenu(MouseEvent e) {
        JPopupMenu popupMenu = new JPopupMenu();

        /*
        JMenuItem showInfoItem = new JMenuItem("Show Info");
        showInfoItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                System.out.println("Node Info: " + selectedNode);
            }
        });
        popupMenu.add(showInfoItem);
         */

        JMenuItem deleteNodeItem = new JMenuItem("Delete Node");
        deleteNodeItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                graph.removeNode(graph.getNodeAt(e.getX(), e.getY()));
                selectedNode = null;
                repaint();
            }
        });
        popupMenu.add(deleteNodeItem);

        popupMenu.show(this, e.getX(), e.getY());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(Color.BLACK);
        for (Connection connection : graph.getConnections()) {
            Point from = connection.getFrom().getPosition();
            Point to = connection.getTo().getPosition();
            g2d.setColor(connection.isMarked() ? Color.GREEN : Color.BLACK);
            g2d.drawLine(from.x, from.y, to.x, to.y);
        }

        for (Node node : graph.getNodes()) {
            Point pos = node.getPosition();
            g2d.setColor(node.getColor());
            g2d.fillOval(pos.x - 20, pos.y - 20, 40, 40);
            g2d.setColor(Color.BLACK);
            g2d.drawString(node.getLabel(), pos.x - 10, pos.y + 5);
        }
    }
}