import java.awt.*;
public interface UIContext {
  public abstract void drawLine(Point point1, Point point2 );

  public abstract void drawLabel(String s, Point p);

  public abstract void drawTriangle(Line line1);
}
