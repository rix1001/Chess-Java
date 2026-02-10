package chesscomponents.chesspiece;

import board.Board;
import guicomponents.ImageLabel;

import java.awt.image.BufferedImage;

public abstract class ChessPiece extends ImageLabel {
    public abstract int getRow();
    public abstract int getCol();
    public abstract ChessPieceColor getColor();
    public abstract void setRow(int row);
    public abstract void setCol(int col);
    public abstract int getValue();
    public abstract BufferedImage getImage();
    public abstract ChessPieceType type();
    public abstract boolean isValidMove(int row, int col, Board board);
    public abstract boolean hasMoved();
    public abstract void setMoved(boolean value);
    public abstract boolean canMove(Board board);
}
