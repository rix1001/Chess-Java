package chesscomponents.chesspiece;

import board.Board;
import utils.MoveValidator;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Knight extends ChessPiece {
    private int row, col;
    private final ChessPieceColor color;
    private BufferedImage img;
    private boolean moved;

    public Knight(int row, int col, ChessPieceColor color) {
        this.row = row;
        this.col = col;
        this.color = color;
        this.moved = false;

        if (color == ChessPieceColor.WHITE) {
            try {
                img = ImageIO.read(new File("img/whiteknight.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        } else {
            try {
                img = ImageIO.read(new File("img/blackknight.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        }
    }

    @Override
    public int getRow() {
        return this.row;
    }

    @Override
    public int getCol() {
        return this.col;
    }

    @Override
    public ChessPieceColor getColor() {
        return this.color;
    }

    @Override
    public void setRow(int row) {
        this.row = row;
    }

    @Override
    public void setCol(int col) {
        this.col = col;
    }

    @Override
    public int getValue() {
        return 3;
    }

    @Override
    public ChessPieceType type() {
        return ChessPieceType.KNIGHT;
    }

    @Override
    public BufferedImage getImage() {
        return img;
    }

    @Override
    public boolean isValidMove(int row, int col, Board board) {
        if (col == this.col + 2) {
            if (row == this.row + 1) {
                return MoveValidator.isValidLMoveRightDown(this, board);
            } else if (row == this.row - 1) {
                return MoveValidator.isValidLMoveRightUp(this, board);
            }
        } else if (col == this.col - 2) {
            if (row == this.row + 1) {
                return MoveValidator.isValidLMoveLeftDown(this, board);
            } else if (row == this.row - 1) {
                return MoveValidator.isValidLMoveLeftUp(this, board);
            }
        } else if (row == this.row + 2) {
            if (col == this.col + 1) {
                return MoveValidator.isValidLMoveDownRight(this, board);
            } else if (col == this.col - 1) {
                return MoveValidator.isValidLMoveDownLeft(this, board);
            }
        } else if (row == this.row - 2) {
            if (col == this.col + 1) {
                return MoveValidator.isValidLMoveUpRight(this, board);
            } else if (col == this.col - 1) {
                return MoveValidator.isValidLMoveUpLeft(this, board);
            }
        }

        return false;
    }

    @Override
    public boolean hasMoved() {
        return moved;
    }

    @Override
    public void setMoved(boolean value) {
        moved = value;
    }

    @Override
    public boolean canMove(Board board) {
        return MoveValidator.isValidLMoveRightDown(this,board)  // if any of these
                || MoveValidator.isValidLMoveRightUp(this,board)  // moves are possibly
                || MoveValidator.isValidLMoveLeftDown(this,board)  // then it can move
                || MoveValidator.isValidLMoveLeftUp(this,board)
                || MoveValidator.isValidLMoveDownRight(this,board)
                || MoveValidator.isValidLMoveDownLeft(this,board)
                || MoveValidator.isValidLMoveUpRight(this,board)
                || MoveValidator.isValidLMoveUpLeft(this,board);
    }
}