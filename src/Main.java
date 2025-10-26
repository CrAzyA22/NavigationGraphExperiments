import javax.swing.*;

public class Main {
    static Visualizer visualizer;

    public static void main(String[] args) {
        SwingUtilities.invokeLater((Runnable) (visualizer = new Visualizer()));
    }

    public static Visualizer getVisualizer() {
        return visualizer;
    }
}