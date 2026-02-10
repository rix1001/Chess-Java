package board;

import chesscomponents.Tile;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class BoardView extends JPanel {
    public BoardView(Board board) {
        init(board);
    }

    public void init(Board board) {   // called during initialization and can be used to reset it
        removeAll();             // resetting
        this.setLayout(new GridLayout(8, 8));

        Tile[][] tiles = board.getTiles();

        Arrays.stream(tiles).forEach(row -> {   // adding every tile to the panel
            Arrays.stream(row).forEach(tile -> this.add(tile));
        });
    }

    public void showMsg(String msg) {
        JOptionPane.showMessageDialog(this,msg);
    }

    @Override
    public Dimension getPreferredSize() {    // Overriding the getPreferredSize method
        if(this.getParent() == null) {       // so the BoardView is always a square,
            return new Dimension(400,400);  // if the layoutManager of the parent respects it
        }

        int size = Math.min(this.getParent().getWidth(),this.getParent().getHeight());

        return new Dimension(size,size);
    }
}
