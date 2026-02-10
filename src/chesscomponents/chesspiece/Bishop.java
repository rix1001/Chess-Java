package chesscomponents.chesspiece;

import board.Board;
import utils.MoveValidator;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Bishop extends ChessPiece {
    private int row,col;
    private final ChessPieceColor color;
    private BufferedImage img;
    private boolean moved;

    public Bishop(int row, int col, ChessPieceColor color) {
        this.row = row;
        this.col = col;
        this.color = color;
        this.moved = false;

        if(color == ChessPieceColor.WHITE) {
            try {
                img = ImageIO.read(new File("img/whitebishop.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        }
        else {
            try {
                img = ImageIO.read(new File("img/blackbishop.PNG"));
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
    public BufferedImage getImage() {
        return img;
    }

    @Override
    public ChessPieceType type() {
        return ChessPieceType.BISHOP;
    }

    @Override
    public boolean isValidMove(int row, int col, Board board) {
        if(row == this.row || col == this.col) {  // cant move in a straight line
            return false;
        }

        if(row > this.row && col > this.col) {  // DIAGONAL DOWN RIGHT
            return MoveValidator.isValidRightDown(this,row,col,board);
        }
        else if(row > this.row) {    // DIAGONAL DOWN LEFT
            return MoveValidator.isValidLeftDown(this,row,col,board);
        }

        else if(col > this.col) {    // DIAGONAL UP RIGHT
            return MoveValidator.isValidRightUp(this,row,col,board);
        }
        else {   // DIAGONAL UP LEFT
            return MoveValidator.isValidLeftUp(this,row,col,board);
        }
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
        int i = 1;

        while(row + i < 8 ||  row - i >= 0) {
            if(col + i < 8) {
                // RIGHT DOWN DIRECTION
                if(row + i < 8 && MoveValidator.isValidRightDown(this,row+i,col+i,board)) {
                    return true;
                }

                // RIGHT UP DIRECTION
                if(row - i >= 0 && MoveValidator.isValidRightUp(this,row-i,col+i,board)) {
                    return true;
                }
            }

            if(col - i >= 0) {
                // LEFT DOWN DIRECTION
                if(row + i < 8 && MoveValidator.isValidLeftDown(this,row+i,col-i,board)) {
                    return true;
                }

                // LEFT UP DIRECTION
                if(row - i >= 0 && MoveValidator.isValidLeftUp(this,row-i,col-i,board)) {
                    return true;
                }
            }

            i++;
        }

        return false;
    }
}
