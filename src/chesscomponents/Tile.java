package chesscomponents;

import chesscomponents.chesspiece.ChessPiece;

import javax.swing.*;
import java.awt.*;

public class Tile extends JPanel {
    private Color color;
    private ChessPiece piece;
    private int row,col;

    public Tile(int row,int col,Color color) {
        this.setLayout(new BorderLayout());

        this.row = row;
        this.col = col;
        this.color = color;
        piece = null;
        this.setBackground(color);
    }

    public Tile(int row, int col, Color color, ChessPiece piece) {
        this.setLayout(new BorderLayout());

        this.setMaximumSize(new Dimension(90,90));

        this.row = row;
        this.col = col;
        this.color = color;
        this.piece = piece;
        this.setBackground(color);
        this.add(piece,BorderLayout.CENTER);
    }

    public void addChessPiece(ChessPiece piece) {
        if(this.piece != null) {      // if there already was a chess piece it gets removed
            this.removeChessPiece();  // and the new one gets added
        }

        this.piece = piece;
        this.add(piece,BorderLayout.CENTER);
        this.repaint();
    }

    public void removeChessPiece() {
        if(this.piece != null) {
            this.remove(this.piece);
            this.piece = null;
            this.repaint();
        }
    }

    public void setChessPiece(ChessPiece piece) {    // only sets the chess piece, doesnt add it
        this.piece = piece;                         // to the panel
    }                                               // might be useful if we want to temporarily change
                                                    // the tile's content

    public int getRow() {
        return this.row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return this.col;
    }

    public void setCol(int col) {
        this.col = col;
    }

    public Color getColor() {
        return this.color;
    }

    public void setColor(Color color) {
        this.color = color;
        this.setBackground(color);
    }

    public ChessPiece getChessPiece() {
        return this.piece;
    }

    public boolean hasPiece() {
        return this.piece != null;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }
}
