package chesscomponents.chesspiece;

import board.Board;
import utils.MoveValidator;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Queen extends ChessPiece {
    private int row,col;
    private final ChessPieceColor color;
    private BufferedImage img;
    private boolean moved;

    public Queen(int row, int col, ChessPieceColor color) {
        this.row = row;
        this.col = col;
        this.color = color;
        this.moved = false;

        if(color == ChessPieceColor.WHITE) {
            try {
                img = ImageIO.read(new File("img/whitequeen.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        }
        else {
            try {
                img = ImageIO.read(new File("img/blackqueen.PNG"));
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
        return 9;
    }

    @Override
    public ChessPieceType type() {
        return ChessPieceType.QUEEN;
    }

    @Override
    public BufferedImage getImage() {
        return img;
    }

    @Override
    public boolean isValidMove(int row, int col, Board board) {
        if(row > this.row && col == this.col) {     // DOWN
            return MoveValidator.isValidDown(this,row,board);
        }
        else if(row < this.row && col == this.col) {   // UP
            return MoveValidator.isValidUp(this,row,board);
        }
        else if(row == this.row && col > this.col) {   // RIGHT
            return MoveValidator.isValidRight(this,col,board);
        }
        else if(row == this.row && col < this.col) {  // LEFT
            return MoveValidator.isValidLeft(this,col,board);
        }
        else if(row > this.row && col > this.col) {  // DOWN
            return MoveValidator.isValidRightDown(this,row,col,board);
        }
        else if(row > this.row) {    // LEFT DOWN
            return MoveValidator.isValidLeftDown(this,row,col,board);
        }
        else if(row < this.row && col > this.col) {  // RIGHT UP
            return MoveValidator.isValidRightUp(this,row,col,board);
        }
        else {   // LEFT UP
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
            if(row + i < 8) {
                if(MoveValidator.isValidDown(this,row+i,board)) {
                    return true;   // DOWN
                }

                if(col + i < 8 && MoveValidator.isValidRightDown(this,row+i,col+i,board)) {
                    return true;   // DOWN RIGHT
                }

                if(col - i >= 0 && MoveValidator.isValidLeftDown(this,row+i,col-i,board)) {
                    return true;   // DOWN LEFT
                }
            }

            if(row - i >= 0) {
                if(MoveValidator.isValidUp(this,row-i,board)) {
                    return true;    // UP
                }

                if(col + i < 8 && MoveValidator.isValidRightUp(this,row-i,col+i,board)) {
                    return true;    // UP RIGHT
                }

                if(col - i >= 0 && MoveValidator.isValidLeftUp(this,row-i,col-i,board)) {
                    return true;    // UP LEFT
                }
            }

            if(col + i < 8 && MoveValidator.isValidRight(this,col+i,board)) {
                return true;       // RIGHT
            }

            if(col - i >= 0 && MoveValidator.isValidLeft(this,col-i,board)) {
                return true;       // LEFT
            }

            i++;
        }

        return false;
    }
}
