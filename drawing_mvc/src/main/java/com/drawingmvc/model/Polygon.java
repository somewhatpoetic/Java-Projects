import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Polygon extends Item {
    private List<Line> lines;

    public Polygon(Point... points) {
        if (points.length < 3) {
            throw new IllegalArgumentException("A polygon needs at least three points.");
        }

        lines = new ArrayList<>();
        for (int i = 0; i < points.length - 1; i++) {
            lines.add(new Line(points[points.length - 1], points[0]));
        }
        lines.add(new Line(points[points.length - 1], points[0]));
    }

    public Polygon() {
        this.lines = new ArrayList<>();
    }

    public void addLine(Line line) {
        lines.add(line);
    }

    public boolean includes(Point point) {
        Boolean value = false;
        for (Line line : lines) {
            value = line.includes(point);
        }
        return value;
    }

    public void render(UIContext uiContext) {
        for (Line line : lines) {
            uiContext.drawLine(line.getPoint1(), line.getPoint2());
        }
    }

    public List<Line> getLines() {
        return new ArrayList<>(lines);
    }

    public void move(Point initial, Point release) {
        // Move each side of the polygon
        for (Line line : lines) {
            line.move(initial, release);
        }
    }

    public String toString() {
        return "Polygon with sides";
    }
}
