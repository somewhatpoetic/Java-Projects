import java.awt.*;

public class Triangle extends Item {
    private Line line1;
    private Line line2;
    private Line line3;

    public Triangle(Point point1, Point point2, Point point3) {
        this.line1 = new Line(point1, point2);
        this.line2 = new Line(point2, point3);
        this.line3 = new Line(point3, point1);
    }

    public Triangle(Point point1, Point point2) {
        this.line1 = new Line(point1, point2);
        this.line2 = new Line(point2);
        line3 = null;
    }

    public Triangle(Point point1) {
        this.line1 = new Line(point1);
        line2 = null;
        line3 = null;
    }

    public Triangle() {
        line1 = null;
        line2 = null;
        line3 = null;
    }

    public void render(UIContext uiContext) {
        // uiContext.drawLine(line1.getPoint1(), line1.getPoint2());
        // uiContext.drawLine(line2.getPoint1(), line2.getPoint2());
        // uiContext.drawLine(line3.getPoint1(), line3.getPoint2());

        uiContext.drawTriangle(line1);
        uiContext.drawTriangle(line2);
        uiContext.drawTriangle(line3);
    }

    public boolean includes(Point point) {
        return line1.includes(point) || line2.includes(point) || line3.includes(point);
    }

    public Point getPoint1() {
        return line1.getPoint1();
    }

    public void setPoint1(Point point) {
        line1.setPoint1(point);
        line3.setPoint2(point);
    }

    public Point getPoint2() {
        return line1.getPoint2();
    }

    public void setPoint2(Point point) {
        line1.setPoint2(point);
        line2.setPoint1(point);
    }

    public Point getPoint3() {
        return line3.getPoint2();
    }

    public void setPoint3(Point point) {
        line2.setPoint2(point);
        line3.setPoint1(point);
    }

    public void move(Point initial, Point release) {
        // Move each line of the triangle
        line1.move(initial, release);
        line2.move(initial, release);
        line3.move(initial, release);
    }

    public String toString() {
        return "Triangle with sides:\n" + line1 + "\n" + line2 + "\n" + line3;
    }
}


