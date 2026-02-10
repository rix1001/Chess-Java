package board;

import chesscomponents.Tile;
import chesscomponents.chesspiece.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private  Tile[][] tiles;
    private  King blackKing;
    private  King whiteKing;
    private  List<ChessPiece> blackPieces;
    private  List<ChessPiece> whitePieces;

    public Board() {
        init();
    }

    public Tile[][] getTiles() {
        return tiles;
    }

    public King getKing(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return whiteKing;
        }
        else {
            return blackKing;
        }
    }

    public List<ChessPiece> getPieces(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return whitePieces;
        }
        else {
            return blackPieces;
        }
    }

    public void init() {
        tiles = new Tile[8][8];

        blackPieces = new ArrayList<>(16);
        whitePieces = new ArrayList<>(16);

        Color currentColor;

        Color color1 = new Color(165, 149, 110);
        Color color2 = new Color(47, 90, 20);

        for(int i=0;i<8;i++) {
            for(int j=0;j<8;j++) {
                if(i % 2 == 0) {
                    if(j % 2 == 0) {
                        currentColor = color1;
                    }
                    else {
                        currentColor = color2;
                    }
                }
                else {
                    if(j % 2 == 0) {
                        currentColor = color2;
                    }
                    else {
                        currentColor = color1;
                    }
                }

                tiles[i][j] = new Tile(i,j,currentColor);
            }
        }

        // ADDING PAWNS TO THE BOARD
        for(int i=0;i<8;i++) {
            Pawn blackPawn = new Pawn(1,i,ChessPieceColor.BLACK);
            tiles[1][i].addChessPiece(blackPawn);
            blackPieces.add(blackPawn);

            Pawn whitePawn = new Pawn(6,i,ChessPieceColor.WHITE);
            tiles[6][i].addChessPiece(whitePawn);
            whitePieces.add(whitePawn);
        }

        // ADDING ROOKS TO THE BOARD
        for(int i=0;i<8;i+=7) {
            Rook blackRook = new Rook(0,i,ChessPieceColor.BLACK);
            tiles[0][i].addChessPiece(blackRook);
            blackPieces.add(blackRook);

            Rook whiteRook = new Rook(7,i,ChessPieceColor.WHITE);
            tiles[7][i].addChessPiece(whiteRook);
            whitePieces.add(whiteRook);
        }

        // ADDING KNIGHTS TO THE BOARD
        for(int i=1;i<7;i+=5) {
            Knight blackKnight = new Knight(0,i,ChessPieceColor.BLACK);
            tiles[0][i].addChessPiece(blackKnight);
            blackPieces.add(blackKnight);

            Knight whiteKnight = new Knight(7,i,ChessPieceColor.WHITE);
            tiles[7][i].addChessPiece(whiteKnight);
            whitePieces.add(whiteKnight);
        }

        // ADDING BISHOPS TO THE BOARD
        for(int i=2;i<6;i+=3) {
            Bishop blackBishop = new Bishop(0,i,ChessPieceColor.BLACK);
            tiles[0][i].addChessPiece(blackBishop);
            blackPieces.add(blackBishop);

            Bishop whiteBishop = new Bishop(7,i,ChessPieceColor.WHITE);
            tiles[7][i].addChessPiece(whiteBishop);
            whitePieces.add(whiteBishop);
        }

        // ADDING QUEENS TO THE BOARD
        Queen blackQueen = new Queen(0,3,ChessPieceColor.BLACK);
        tiles[0][3].addChessPiece(blackQueen);
        blackPieces.add(blackQueen);

        Queen whiteQueen = new Queen(7,3,ChessPieceColor.WHITE);
        tiles[7][3].addChessPiece(whiteQueen);
        whitePieces.add(whiteQueen);


        // ADDING KINGS TO THE BOARD
        blackKing = new King(0,4, ChessPieceColor.BLACK);
        tiles[0][4].addChessPiece(blackKing);
        blackPieces.add(blackKing);

        whiteKing = new King(7,4, ChessPieceColor.WHITE);
        tiles[7][4].addChessPiece(whiteKing);
        whitePieces.add(whiteKing);
    }
}
