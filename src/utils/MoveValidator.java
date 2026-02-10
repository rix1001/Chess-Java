package utils;

import board.Board;
import chesscomponents.Tile;
import chesscomponents.chesspiece.*;

import java.util.List;

public class MoveValidator {
    public static boolean canMove(ChessPieceColor color,Board board) {
        List<ChessPiece> pieces = board.getPieces(color);

        for(ChessPiece piece : pieces) {
            if(piece.canMove(board)) {
                return true;
            }
        }

        return false;
    }

    private static King kingOfPiece(ChessPiece piece,Board board) {
        return piece.getColor() == ChessPieceColor.WHITE ? board.getKing(ChessPieceColor.WHITE)
                : board.getKing(ChessPieceColor.BLACK);
    }

    private static boolean isKingSafeAfterChange
            (ChessPiece piece,King king,Board board,int newRow,int newCol) {

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        if(piece == king) {   // if the king is making the move we have to change it's position
            king.setRow(newRow);    // so when we check if it's danger we will check the new position
            king.setCol(newCol);
        }

        Tile[][] tiles = board.getTiles();

        ChessPiece tmpPiece = tiles[newRow][newCol].getChessPiece();

        tiles[newRow][newCol].setChessPiece(piece);   // temporarily changing the
        tiles[pRow][pCol].setChessPiece(null);       // position of the chess piece

        // to check if the king would be in check
        boolean value = king.inCheck(board);

        if(piece == king) {      // setting the position back after we checked if it's in danger
            king.setRow(pRow);
            king.setCol(pCol);
        }

        tiles[newRow][newCol].setChessPiece(tmpPiece);
        tiles[pRow][pCol].setChessPiece(piece);

        return !value;    // if the king is still safe after the move
                            // then it is a valid move
    }


    public static boolean isValidRight(ChessPiece piece, int col, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.min(col+1,8);

        for (int i = 1; pCol + i < n; i++) {
            if (tiles[pRow][pCol + i].hasPiece()) {
                if (tiles[pRow][pCol + i].getChessPiece().getColor() != piece.getColor()) {
                    if (col == pCol + i) {
                        return isKingSafeAfterChange(piece,king,board,pRow,col);
                    }
                }

                break;

            } else if (col == pCol + i) {
                return isKingSafeAfterChange(piece,king,board,pRow,col);
            }
        }

        return false;
    }

    public static boolean isValidLeft(ChessPiece piece, int col, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.max(col,0);

        for (int i = 1; pCol - i >= 0; i++) {
            if (tiles[pRow][pCol - i].hasPiece()) {
                if (tiles[pRow][pCol - i].getChessPiece().getColor() != piece.getColor()) {
                    if (col == pCol - i) {
                        return isKingSafeAfterChange(piece,king,board,pRow,col);
                    }
                }

                break;

            } else if (col == pCol - i) {
                return isKingSafeAfterChange(piece,king,board,pRow,col);
            }
        }

        return false;
    }


    public static boolean isValidDown(ChessPiece piece, int row, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.min(row+1,8);

        for (int i = 1; pRow + i < n; i++) {
            if (tiles[pRow + i][pCol].hasPiece()) {
                if (tiles[pRow + i][pCol].getChessPiece().getColor() != piece.getColor()) {
                    if (row == pRow + i) {
                        return isKingSafeAfterChange(piece,king,board,row,pCol);
                    }
                }

                break;

            } else if (row == pRow + i) {
                return isKingSafeAfterChange(piece,king,board,row,pCol);
            }
        }

        return false;
    }


    public static boolean isValidUp(ChessPiece piece, int row, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.max(row,0);

        for (int i = 1; pRow - i >= n; i++) {
            if (tiles[pRow - i][pCol].hasPiece()) {
                if (tiles[pRow - i][pCol].getChessPiece().getColor() != piece.getColor()) {
                    if (row == pRow - i) {
                        return isKingSafeAfterChange(piece,king,board,row,pCol);
                    }
                }

                break;

            } else if (row == pRow - i) {
                return isKingSafeAfterChange(piece,king,board,row,pCol);
            }
        }

        return false;
    }


    public static boolean isValidRightDown(ChessPiece piece, int row,int col, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.min(col+1,8);
        int m = Math.min(row+1,8);

        for (int i = 1;pCol + i < n && pRow + i < m; i++) {
            if (tiles[pRow + i][pCol + i].hasPiece()) {
                if (tiles[pRow + i][pCol + i].getChessPiece().getColor() != piece.getColor()) {
                    if (col == pCol + i && row == pRow + i) {
                        return isKingSafeAfterChange(piece,king,board,row,col);
                    }
                }

                break;

            } else if (col == pCol + i && row == pRow + i) {
                return isKingSafeAfterChange(piece,king,board,row,col);
            }
        }

        return false;
    }

    public static boolean isValidRightUp(ChessPiece piece, int row,int col, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.min(col+1,8);
        int m = Math.max(row,0);

        for (int i = 1;pCol + i < n && pRow - i >= m; i++) {
            if (tiles[pRow - i][pCol + i].hasPiece()) {
                if (tiles[pRow - i][pCol + i].getChessPiece().getColor() != piece.getColor()) {
                    if (col == pCol + i && row == pRow - i) {
                        return isKingSafeAfterChange(piece,king,board,row,col);
                    }
                }

                break;

            } else if (col == pCol + i && row == pRow - i) {
                return isKingSafeAfterChange(piece,king,board,row,col);
            }
        }

        return false;
    }

    public static boolean isValidLeftDown(ChessPiece piece, int row,int col, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.max(col,0);
        int m = Math.min(row+1,8);

        for (int i = 1;pCol - i >= n && pRow + i < m; i++) {
            if (tiles[pRow + i][pCol - i].hasPiece()) {
                if (tiles[pRow + i][pCol - i].getChessPiece().getColor() != piece.getColor()) {
                    if (col == pCol - i && row == pRow + i) {
                        return isKingSafeAfterChange(piece,king,board,row,col);
                    }
                }

                break;

            } else if (col == pCol - i && row == pRow + i) {
                return isKingSafeAfterChange(piece,king,board,row,col);
            }
        }

        return false;
    }

    public static boolean isValidLeftUp(ChessPiece piece, int row,int col, Board board) {
        King king = kingOfPiece(piece,board);

        int pRow = piece.getRow();
        int pCol = piece.getCol();

        Tile[][] tiles = board.getTiles();

        int n = Math.max(col,0);
        int m = Math.max(row,0);

        for (int i = 1;pCol - i >= n && pRow - i >= m; i++) {
            if (tiles[pRow - i][pCol - i].hasPiece()) {
                if (tiles[pRow - i][pCol - i].getChessPiece().getColor() != piece.getColor()) {
                    if (col == pCol - i && row == pRow - i) {
                        return isKingSafeAfterChange(piece,king,board,row,col);
                    }
                }

                break;

            } else if (col == pCol - i && row == pRow - i) {
                return isKingSafeAfterChange(piece,king,board,row,col);
            }
        }

        return false;
    }

                                                // can only be valid for the knight
    public static boolean isValidLMoveRightDown(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row + 1 >= 8 || col + 2 >= 8) {  // out of bounds
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row+1][col+2].hasPiece()
                && tiles[row+1][col+2].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row+1,col+2);
    }


                                            // can only be valid for the knight
    public static boolean isValidLMoveRightUp(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row - 1 < 0 || col + 2 >= 8) {  // out of bounds
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row-1][col+2].hasPiece()
                && tiles[row-1][col+2].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row-1,col+2);
    }

                                              // can only be valid for the knight
    public static boolean isValidLMoveLeftDown(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row + 1 >= 8 || col - 2 < 0) {  // out of bound
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row+1][col-2].hasPiece()
                && tiles[row+1][col-2].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row+1,col-2);
    }

                                            // can only be valid for the knight
    public static boolean isValidLMoveLeftUp(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row - 1 < 0 || col - 2 < 0) {  // out of bound
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row-1][col-2].hasPiece()
                && tiles[row-1][col-2].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row-1,col-2);
    }

                                             // can only be valid for the knight
    public static boolean isValidLMoveUpRight(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row - 2 < 0 || col + 1 >= 8) {  // out of bound
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row-2][col+1].hasPiece()
                && tiles[row-2][col+1].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row-2,col+1);
    }


                                            // can only be valid for the knight
    public static boolean isValidLMoveUpLeft(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row - 2 < 0 || col - 1 < 0) {  // out of bound
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row-2][col-1].hasPiece()
                && tiles[row-2][col-1].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row-2,col-1);
    }


                                                // can only be valid for the knight
    public static boolean isValidLMoveDownRight(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row + 2 >= 8 || col + 1 >= 8) {  // out of bound
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row+2][col+1].hasPiece()
                && tiles[row+2][col+1].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row+2,col+1);
    }


                                            // can only be valid for the knight
    public static boolean isValidLMoveDownLeft(Knight knight, Board board) {
        int row = knight.getRow();
        int col = knight.getCol();

        if(row + 2 >= 8 || col - 1 < 0) {  // out of bound
            return false;
        }

        King king = kingOfPiece(knight,board);

        Tile[][] tiles = board.getTiles();

        if(tiles[row+2][col-1].hasPiece()
                && tiles[row+2][col-1].getChessPiece().getColor() == knight.getColor()) {
            return false;
        }

        return isKingSafeAfterChange(knight,king,board,row+2,col-1);
    }


    public static boolean isValidDownPAWN(Pawn pawn, int row, Board board) {
        ChessPieceColor color = pawn.getColor();

        if(color == ChessPieceColor.WHITE) {
            return false;
        }

        int pRow = pawn.getRow();
        int pCol = pawn.getCol();

        if(row >= 8 || pRow == 7) {
            return false;
        }

        Tile[][] tiles = board.getTiles();

        if(tiles[pRow+1][pCol].hasPiece()) {
            return false;
        }

        King king = board.getKing(color);

        if(row == pRow + 1) {
            return isKingSafeAfterChange(pawn,king,board,row,pCol);
        }
        else if(row == pRow + 2 && !pawn.hasMoved() && !tiles[row][pCol].hasPiece()) {   // only can move down 2 tiles if its
            return isKingSafeAfterChange(pawn,king,board,row,pCol);  // the first move of the pawn
        }

        return false;
    }

    public static boolean isValidUpPAWN(Pawn pawn, int row, Board board) {
        ChessPieceColor color = pawn.getColor();

        if(color == ChessPieceColor.BLACK) {
            return false;
        }

        int pRow = pawn.getRow();
        int pCol = pawn.getCol();

        if(row < 0 || pRow == 0) {
            return false;
        }

        Tile[][] tiles = board.getTiles();

        if(tiles[pRow-1][pCol].hasPiece()) {
            return false;
        }

        King king = board.getKing(color);

        if(row == pRow - 1) {
            return isKingSafeAfterChange(pawn,king,board,row,pCol);
        }
        else if(row == pRow - 2 && !pawn.hasMoved() && !tiles[row][pCol].hasPiece()) {   // only can move down 2 tiles if its
            return isKingSafeAfterChange(pawn,king,board,row,pCol);  // the first move of the pawn
        }

        return false;
    }

    public static boolean isValidDownRightPAWN(Pawn pawn,Board board) {
        ChessPieceColor color = pawn.getColor();

        if(color == ChessPieceColor.WHITE) {
            return false;
        }

        int pRow = pawn.getRow();
        int pCol = pawn.getCol();

        Tile[][] tiles = board.getTiles();
        King king = board.getKing(ChessPieceColor.BLACK);

        if(pRow + 1 < 8 && pCol + 1 < 8 && tiles[pRow+1][pCol+1].hasPiece()
                && tiles[pRow+1][pCol+1].getChessPiece().getColor() != color) {
            return isKingSafeAfterChange(pawn,king,board,pRow+1,pCol+1);
        }

        return false;
    }

    public static boolean isValidDownLeftPAWN(Pawn pawn,Board board) {
        ChessPieceColor color = pawn.getColor();

        if(color == ChessPieceColor.WHITE) {
            return false;
        }

        int pRow = pawn.getRow();
        int pCol = pawn.getCol();

        Tile[][] tiles = board.getTiles();
        King king = board.getKing(ChessPieceColor.BLACK);

        if(pRow + 1 < 8 && pCol - 1 >= 0 && tiles[pRow+1][pCol-1].hasPiece()
                && tiles[pRow+1][pCol-1].getChessPiece().getColor() != color) {
            return isKingSafeAfterChange(pawn,king,board,pRow+1,pCol-1);
        }

        return false;
    }

    public static boolean isValidUpRightPAWN(Pawn pawn,Board board) {
        ChessPieceColor color = pawn.getColor();

        if(color == ChessPieceColor.BLACK) {
            return false;
        }

        int pRow = pawn.getRow();
        int pCol = pawn.getCol();

        Tile[][] tiles = board.getTiles();
        King king = board.getKing(ChessPieceColor.WHITE);

        if(pRow - 1 >= 0 && pCol + 1 < 8 && tiles[pRow-1][pCol+1].hasPiece()
                && tiles[pRow-1][pCol+1].getChessPiece().getColor() != color) {
            return isKingSafeAfterChange(pawn,king,board,pRow-1,pCol+1);
        }

        return false;
    }

    public static boolean isValidUpLeftPAWN(Pawn pawn,Board board) {
        ChessPieceColor color = pawn.getColor();

        if(color == ChessPieceColor.BLACK) {
            return false;
        }

        int pRow = pawn.getRow();
        int pCol = pawn.getCol();

        Tile[][] tiles = board.getTiles();
        King king = board.getKing(ChessPieceColor.WHITE);

        if(pRow - 1 >= 0 && pCol - 1 >= 0 && tiles[pRow-1][pCol-1].hasPiece()
                && tiles[pRow-1][pCol-1].getChessPiece().getColor() != color) {
            return isKingSafeAfterChange(pawn,king,board,pRow-1,pCol-1);
        }

        return false;
    }


    public static boolean isValidCastle(King king,Rook rook,Board board) {
        if(king.getColor() != rook.getColor()) {
            return false;
        }

        if(king.hasMoved() || rook.hasMoved()) {
            return false;
        }

        if(king.inCheck(board)) {
            return false;
        }

        Tile[][] tiles = board.getTiles();

        int kCol = king.getCol();

        int rRow = rook.getRow();
        int rCol = rook.getCol();

        if(rCol > kCol) {
            for(int i=kCol+1;i<rCol;i++) {
                if(tiles[rRow][i].hasPiece()) {      // the path isnt clear between the rook and king
                    return false;
                }
            }
            return  isKingSafeAfterChange(king,king,board,rRow,kCol+1) &&
                    isKingSafeAfterChange(king,king,board,rRow,kCol+2);
        }
        else {
            for(int i=kCol-1;i > rCol;i--) {
                if(tiles[rRow][i].hasPiece()) {    // the path isnt clear between the rook and king
                    return false;
                }
            }

            return  isKingSafeAfterChange(king,king,board,rRow,kCol-1) &&
                    isKingSafeAfterChange(king,king,board,rRow,kCol-2);
        }
    }
}
