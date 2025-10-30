import java.awt.*;
import java.awt.event.*;

public class MyShapes extends Frame {

    public MyShapes() {
        super("My shapes");
        setSize(300, 300);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void paint(Graphics g) {
        //g.setColor(new Color(150, 75, 0));
        g.drawOval(30, 30, 100, 100);
        g.fillOval(50, 50, 20, 20);
        g.fillOval(90, 50, 20, 20);
        g.drawArc(50, 80, 60, 30, 180, 180);
    }

    public static void main(String[] args) {
        new MyShapes(); // Create window and show the smiley
    }
}

