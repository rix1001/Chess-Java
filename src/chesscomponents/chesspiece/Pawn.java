package chesscomponents.chesspiece;

import board.Board;
import utils.MoveValidator;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class Pawn extends ChessPiece {
    private int row,col;
    private final ChessPieceColor color;
    private boolean moved;
    private BufferedImage img;

    public Pawn(int row, int col, ChessPieceColor color) {
        super();

        this.row = row;
        this.col = col;
        this.color = color;
        this.moved = false;

        if(color == ChessPieceColor.WHITE) {
            try {
                img = ImageIO.read(new File("img/whitepawn.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        }
        else {
            try {
                img = ImageIO.read(new File("img/blackpawn.PNG"));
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
        return 1;
    }

    @Override
    public BufferedImage getImage() {
        return img;
    }

    @Override
    public ChessPieceType type() {
        return ChessPieceType.PAWN;
    }

    @Override
    public boolean isValidMove(int row, int col, Board board) {
        if(col == this.col) {
            if(row > this.row) {
                return MoveValidator.isValidDownPAWN(this,row,board);
            }
            else {
                return MoveValidator.isValidUpPAWN(this,row,board);
            }
        }
        else if(col == this.col + 1) {
            if(row == this.row + 1) {
                return MoveValidator.isValidDownRightPAWN(this,board);
            }
            else if(row == this.row - 1) {
                return MoveValidator.isValidUpRightPAWN(this,board);
            }
        }
        else if(col == this.col - 1) {
            if(row == this.row + 1) {
                return MoveValidator.isValidDownLeftPAWN(this,board);
            }
            else if(row == this.row - 1) {
                return MoveValidator.isValidUpLeftPAWN(this,board);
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
        for(int i=1;i<=2;i++) {      // firsly checking if it can move in a straight line
            if(MoveValidator.isValidDownPAWN(this,row+i,board)   // checking both directions
                    || MoveValidator.isValidUpPAWN(this,row-i,board)) { // for both colors
                return true;
            }
        }

        return MoveValidator.isValidDownRightPAWN(this,board)     // otherwise checking if it can
                || MoveValidator.isValidDownLeftPAWN(this,board)  // move diagonally
                || MoveValidator.isValidUpRightPAWN(this,board)
                || MoveValidator.isValidUpLeftPAWN(this,board);
    }
}
