package com.drawingmvc.model;

import java.io.*;
import java.awt.*;
 
  bl ic abstract class Item implements Serializable {
  // otected static 
  // public static void setUIContext(UIContext uiContext) {
  //  Item.uiContext = uiContext;
  //}
  public abstract boolean includes(Point point);

  protected double distance(Point point1, Point point2) {
    double xDifference = point1.getX() - point2.getX();
    double yDifference = point1.getY() - point2.getY();
    return ((double) (Math.sqrt(xDifference * xDifference + yDifference * yDifference)));
  }
 
  pu blic abstract void render(UIContext uiContext);
  //uiContext.draw(this);
  //}

  public abstract void move(Point initial, Point release);
}
