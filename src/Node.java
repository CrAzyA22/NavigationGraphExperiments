import java.awt.*;
import java.io.Serializable;

public class Node implements Serializable {
    private String label;
    private Point position;
    private Color color;

    public Node(String label, int x, int y, Color color) {
        this.label = label;
        this.position = new Point(x, y);
        this.color = color;
    }

    public String getLabel() {
        return label;
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }

    public void setPosition(int x, int y) {
        this.position.setLocation(x, y);
    }

    public Color getColor() {
        return color;
    }

    @Override
    public String toString() {
        return "Node{" +
                "label='" + label + '\'' +
                ", position=" + position +
                ", color=" + color +
                '}';
    }
}