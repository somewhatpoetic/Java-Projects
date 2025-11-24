import java.text.*;
import java.io.*;
import java.awt.*;
import java.awt.event.*;
import java.lang.*;
import javax.swing.*;
import java.util.*;
class MoveCommand extends Command {
  private Vector itemList;

  public MoveCommand(Point initial, Point release) {
    itemList = new Vector();

    Enumeration enumeration = model.getSelectedItems();
    while (enumeration.hasMoreElements()) {
      Item item = (Item)(enumeration.nextElement());
      itemList.add(item);
    }
    model.moveSelectedItems(initial, release);
  }

  public boolean undo() {
    Enumeration enumeration = itemList.elements();
    while (enumeration.hasMoreElements()) {
      Item item = (Item) (enumeration.nextElement());
      model.addItem(item);
      model.markSelected(item);
    }
    return true;
  }

  public boolean redo() {
    execute();
    return true;
  }

  public void execute() {
  }
}

