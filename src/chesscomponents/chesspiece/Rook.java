package chesscomponents.chesspiece;

import board.Board;
import utils.MoveValidator;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Rook extends ChessPiece {
    private int row,col;
    private final ChessPieceColor color;
    private BufferedImage img;
    private boolean moved;

    public Rook(int row, int col, ChessPieceColor color) {
        this.row = row;
        this.col = col;
        this.color = color;
        this.moved = false;

        if(color == ChessPieceColor.WHITE) {
            try {
                img = ImageIO.read(new File("img/whiterook.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        }
        else if(color == ChessPieceColor.BLACK) {
            try {
                img = ImageIO.read(new File("img/blackrook.PNG"));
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
        return 5;
    }

    @Override
    public BufferedImage getImage() {
        return img;
    }

    @Override
    public ChessPieceType type() {
        return ChessPieceType.ROOK;
    }

    @Override
    public boolean isValidMove(int row, int col, Board board) {
        if(row != this.row && col != this.col) {   // cant move diagonally
            return false;
        }

        if(row > this.row) {
            return MoveValidator.isValidDown(this,row,board);
        }
        else if(row < this.row) {
            return MoveValidator.isValidUp(this,row,board);
        }
        else if(col > this.col) {
            return MoveValidator.isValidRight(this,col,board);
        }
        else if(col < this.col) {
            return MoveValidator.isValidLeft(this,col,board);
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
        int i = 1;

        while(row + i < 8 || row - i >= 0 || col + i < 8 || col - i >= 0) {
            if(row + i < 8 && MoveValidator.isValidDown(this,row+i,board)) {
                return true;
            }

            if(row - i >= 0 && MoveValidator.isValidUp(this,row-i,board)) {
                return true;
            }

            if(col + i < 8 && MoveValidator.isValidRight(this,col+i,board)) {
                return true;
            }

            if(col - i >= 0 && MoveValidator.isValidLeft(this,col-i,board)) {
                return true;
            }

            i++;
        }

        return false;
    }
}
