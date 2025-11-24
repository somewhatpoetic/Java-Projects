import javax.swing.*;
import java.awt.event.*;
import java.awt.*;

public class MoveButton extends JButton implements ActionListener {
    protected JPanel drawingPanel;
    protected View view;
    private MouseHandler mouseHandler;
    private MoveCommand moveCommand;
    private UndoManager undoManager;

    public MoveButton(UndoManager undoManager, View jFrame, JPanel jPanel) {
        super("Move");
        this.undoManager = undoManager;
        addActionListener(this);
        view = jFrame;
        drawingPanel = jPanel;
        mouseHandler = new MouseHandler();
    }

    public void actionPerformed(ActionEvent event) {
        view.setCursor(new Cursor(Cursor.MOVE_CURSOR));
        // Change cursor when the button is clicked
        drawingPanel.addMouseListener(mouseHandler);
        // Start listening for mouse events on the drawing panel
    }

    private class MouseHandler extends MouseAdapter {
        private Point initialPoint;

        @Override
        public void mousePressed(MouseEvent e) {
            initialPoint = e.getPoint();
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            Point endPoint = e.getPoint();
            if (initialPoint != null) {
                moveCommand = new MoveCommand(View.mapPoint(initialPoint), View.mapPoint(endPoint));
                undoManager.beginCommand(moveCommand);
                moveCommand.execute(); // Move the items immediately on mouse release
                undoManager.endCommand(moveCommand);
                initialPoint = null;
            }
            view.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
            drawingPanel.removeMouseListener(this);
        }
    }
}
