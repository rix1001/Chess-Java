package chesscomponents.chesspiece;

import board.Board;
import chesscomponents.Tile;
import utils.MoveValidator;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class King extends ChessPiece {
    private int row,col;
    private final ChessPieceColor color;
    private BufferedImage img;
    private boolean moved;


    public King(int row, int col, ChessPieceColor color) {
        this.row = row;
        this.col = col;
        this.color = color;
        this.moved = false;

        if(color == ChessPieceColor.WHITE) {
            try {
                img = ImageIO.read(new File("img/whiteking.PNG"));
                this.setImage(img);
            } catch (IOException ex) {
                System.out.println(ex);
            }
        }
        else {
            try {
                img = ImageIO.read(new File("img/blackking.PNG"));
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
        return Integer.MAX_VALUE;
    }

    @Override
    public BufferedImage getImage() {
        return img;
    }

    @Override
    public ChessPieceType type() {
        return ChessPieceType.KING;
    }

    @Override
    public boolean isValidMove(int row, int col, Board board) {
        King otherKing = board.getKing   // getting the other king
                (this.color == ChessPieceColor.WHITE ? ChessPieceColor.BLACK : ChessPieceColor.WHITE);

        // if the other king can reach the new position of this king, then it's an invalid move
        if(Math.abs(row-otherKing.getRow()) <= 1 && Math.abs(col-otherKing.getCol()) <= 1) {
            return false;
        }


        if(col == this.col) {
            if(row == this.row + 1) {    // DOWN
                return MoveValidator.isValidDown(this,row,board);
            }
            else if(row == this.row - 1) {  // UP
                return MoveValidator.isValidUp(this,row,board);
            }
        }
        else if(col == this.col + 1) {
            if(row == this.row) {  // RIGHT
                return MoveValidator.isValidRight(this,col,board);
            }
            else if(row == this.row + 1) {  // RIGHT DOWN
                return MoveValidator.isValidRightDown(this,row,col,board);
            }
            else if(row == this.row - 1) { // RIGHT UP
                System.out.println(MoveValidator.isValidRightUp(this,row,col,board));
                return MoveValidator.isValidRightUp(this,row,col,board);
            }
        }
        else if(col == this.col - 1) {
            if(row == this.row) {  // LEFT
                return MoveValidator.isValidLeft(this,col,board);
            }
            else if(row == this.row + 1) {   // LEFT DOWN
                return MoveValidator.isValidLeftDown(this,row,col,board);
            }
            else if(row == this.row - 1) {   // LEFT UP
                return MoveValidator.isValidLeftUp(this,row,col,board);
            }
        }

        return false;
    }


    public boolean inCheck(Board board) {   // checking if the king is currently in check
        Tile[][] tiles = board.getTiles();  // by checking if any of the pieces of the opposite
                                            // color can move to the tile the king is currently on
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (tiles[i][j].hasPiece() && tiles[i][j].getChessPiece().getColor() != this.color
                        && tiles[i][j].getChessPiece().isValidMove(row, col, board)) {
                    return true;
                }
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
        if(col + 1 < 8) {   // RIGHT
            if(MoveValidator.isValidRight(this,col+1,board)) {
                return true;
            }

            if(row + 1 < 8 && MoveValidator.isValidRightDown(this,row+1,col+1,board)) {
                return true;      // RIGHT DOWN
            }

            if(row - 1 >= 0 && MoveValidator.isValidRightUp(this,row-1,col+1,board)) {
                return true;   // RIGHT UP
            }
        }

        if(col - 1 >= 0) {   // LEFT
            if(MoveValidator.isValidLeft(this,col-1,board)) {
                return true;
            }

            if(row + 1 < 8 && MoveValidator.isValidLeftDown(this,row+1,col-1,board)) {
                return true;   // LEFT DOWN
            }

            if(row - 1 >= 0 && MoveValidator.isValidLeftUp(this,row-1,col-1,board)) {
                return true;    // LEFT UP
            }
        }

        if(row + 1 < 8 && MoveValidator.isValidDown(this,row+1,board)) {
            return true;    // DOWN
        }

        return row - 1 >= 0 && MoveValidator.isValidUp(this,row-1,board);  // UP
    }
}
