import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;


// initializa point
class MyPoint {
    public int x, y;

    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

// Framework for shape
abstract class Shape {
    protected MyPoint start;
    protected MyPoint end;

    public Shape(MyPoint start, MyPoint end) {
        this.start = start;
        this.end = end;
    }

    public abstract void draw(Graphics g);
}

class DiamondShape extends Shape {
    public DiamondShape(MyPoint start, MyPoint end) {
        super(start, end);
    }
    
    @Override
    public void draw(Graphics g) {
        
        MyPoint top = new MyPoint((start.x + end.x) / 2, start.y);
        MyPoint bottom = new MyPoint((start.x + end.x) / 2, end.y);
        MyPoint left = new MyPoint(start.x, (start.y + end.y) / 2);
        MyPoint right = new MyPoint(end.x, (start.y + end.y) / 2);
        
        int[] xs = { top.x, right.x, bottom.x, left.x, top.x };
        int[] ys = { top.y, right.y, bottom.y, left.y, top.y };
        
        g.drawPolygon(xs, ys, 4);
    }


}

class LineShape extends Shape {
    public LineShape(MyPoint start, MyPoint end) {
        super(start, end);
    }

    @Override
    public void draw(Graphics g) {
        g.drawLine(start.x, start.y, end.x, end.y);
    }

}



class RectangleShape extends Shape {
    public RectangleShape(MyPoint start, MyPoint end) {
        super(start, end);
    }

    @Override
    public void draw(Graphics g) {
        int x = Math.min(start.x, end.x);
        int y = Math.min(start.y, end.y);
        int w = Math.abs(start.x - end.x);
        int h = Math.abs(start.y - end.y);

        g.drawRect(x, y, w, h);
    }
}

class CircleShape extends Shape {
    public CircleShape(MyPoint start, MyPoint end) {
        super(start, end);
    }

    @Override
    public void draw(Graphics g) {
        int x = Math.min(start.x, end.x);
        int y = Math.min(start.y, end.y);
        int w = Math.abs(start.x - end.x);
        int h = Math.abs(start.y - end.y);

        int d = Math.max(w, h);
        g.drawOval(x, y, d, d);
    }
}

class TriangleShape extends Shape {
    public TriangleShape(MyPoint start, MyPoint end) {
        super(start, end);
    }

    @Override
    public void draw(Graphics g) {
        int x1 = start.x;
        int y1 = end.y;

        int x2 = end.x;
        int y2 = end.y;

        int x3 = (start.x + end.x) / 2;
        int y3 = start.y;

        int[] xs = { x1, x2, x3 };
        int[] ys = { y1, y2, y3 };

        g.drawPolygon(xs, ys, 3);
    }
}

class DrawPanel extends JPanel implements MouseListener, 
MouseMotionListener {

    public static final int RECTANGLE = 0;
    public static final int CIRCLE = 1;
    public static final int TRIANGLE = 2;
    public static final int LINE = 3;
    public static final int DIAMOND = 4;

    private int currentShapeType = RECTANGLE;

    private MyPoint startPoint = null;
    private MyPoint endPoint = null;

    private ArrayList<Shape> shapes = new ArrayList<>();

    public DrawPanel() {
        addMouseListener(this);
        addMouseMotionListener(this);
        setBackground(Color.WHITE);
    }

    public void setShapeType(int type) {
        this.currentShapeType = type;
    }

    private Shape createShape(MyPoint s, MyPoint e) {
        return switch (currentShapeType) {
            case CIRCLE -> new CircleShape(s, e);
            case TRIANGLE -> new TriangleShape(s, e);
            case LINE -> new LineShape(s, e);
            case DIAMOND -> new DiamondShape(s, e);
            default -> new RectangleShape(s, e);
        };
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) shape.draw(g);

        if (startPoint != null && endPoint != null) {
            createShape(startPoint, endPoint).draw(g);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        startPoint = new MyPoint(e.getX(), e.getY());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        endPoint = new MyPoint(e.getX(), e.getY());
        repaint();
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        endPoint = new MyPoint(e.getX(), e.getY());
        shapes.add(createShape(startPoint, endPoint));
        startPoint = endPoint = null;
        repaint();
    }

    @Override public void mouseClicked(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {}
}

public class SimplePaintGUI extends JFrame {

    public SimplePaintGUI() {
        setTitle("Simple Paint");
        setSize(900, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DrawPanel drawPanel = new DrawPanel();

        JPanel panel = new JPanel();
        JButton btnRect = new JButton("Rectangle");
        JButton btnCircle = new JButton("Circle");
        JButton btnTriangle = new JButton("Triangle");
        JButton btnLine = new JButton("Line");
        JButton btnDiamond = new JButton("Diamond");

        btnRect.addActionListener(e -> drawPanel.setShapeType(DrawPanel.RECTANGLE));
        btnCircle.addActionListener(e -> drawPanel.setShapeType(DrawPanel.CIRCLE));
        btnTriangle.addActionListener(e -> drawPanel.setShapeType(DrawPanel.TRIANGLE));
        btnLine.addActionListener(e -> drawPanel.setShapeType(DrawPanel.LINE));
        btnDiamond.addActionListener(e -> drawPanel.setShapeType(DrawPanel.DIAMOND));

        panel.add(btnRect);
        panel.add(btnCircle);
        panel.add(btnTriangle);
        panel.add(btnLine);
        panel.add(btnDiamond);

        add(panel, BorderLayout.NORTH);
        add(drawPanel, BorderLayout.CENTER);

        setVisible(true);
    }

    public static void main(String[] args) {
        new SimplePaintGUI();
    }
}
