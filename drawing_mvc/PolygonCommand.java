import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PolygonCommand extends Command {
    private Polygon polygon;
    private List<Point> points;

    public PolygonCommand() {
        this.points = new ArrayList<>();
        this.polygon = new Polygon();
    }

    public void addPoint(Point point) {
        points.add(point);
        updatePolygon();
    }

    private void updatePolygon() {
        polygon = new Polygon();
        for (int i = 0; i < points.size() - 1; i++) {
            polygon.addLine(new Line(points.get(i), points.get(i + 1)));
        }
    }

    public void execute() {
        model.addItem(polygon);
    }

    public boolean undo() {
        model.removeItem(polygon);
        return true;
    }

    public boolean redo() {
        execute();
        return true;
    }

    public boolean end() {
        if (points.size() < 2) {
            undo();
            return false;
        }
        return true;
    }
}
