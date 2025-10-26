import java.io.Serializable;

public class Connection implements Serializable {
    private Node from;
    private Node to;

    private boolean marked;

    public Connection(Node from, Node to) {
        this.from = from;
        this.to = to;
    }

    public Node getFrom() {
        return from;
    }

    public Node getTo() {
        return to;
    }

    public boolean isMarked() {
        return marked;
    }

    public void setMarked(boolean marked) {
        this.marked = marked;
    }

    @Override
    public String toString() {
        return "Connection{" +
                "from=" + from +
                ", to=" + to +
                ", marked=" + marked +
                '}';
    }
}