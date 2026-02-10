package board;

import chesstimer.ChessTimer;
import chesscomponents.Tile;
import chesscomponents.chesspiece.*;
import stats.Stats;
import utils.MoveValidator;
import utils.Sound;

import javax.swing.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class BoardControl {
    private Board board;
    private BoardView boardView;
    private ChessPiece chosenPiece = null;
    private ChessPieceColor currentTurn;
    private int blackMaterial,whiteMaterial,numberOfMoves;
    private ChessTimer blackTimer,whiteTimer;
    private JLabel blackMaterialLabel,whiteMaterialLabel;
    private boolean gameIsOver,started;
    private Stats stats;
    private Sound moveSound,checkSound;

    public BoardControl(Board board,BoardView boardView, ChessTimer blackTimer, ChessTimer whiteTimer,
                        JLabel blackMaterialLabel, JLabel whiteMaterialLabel, Stats stats) {

        init(board,boardView,blackTimer,whiteTimer,blackMaterialLabel,whiteMaterialLabel,stats);
    }

    // called during initialization and can be used to reset the boardControl
    public void init(Board board,BoardView boardView, ChessTimer blackTimer, ChessTimer whiteTimer,
                     JLabel blackMaterialLabel, JLabel whiteMaterialLabel, Stats stats) {

        blackMaterial = 0;
        whiteMaterial = 0;
        numberOfMoves = 0;

        this.gameIsOver = false;
        this.started = false;

        this.currentTurn = ChessPieceColor.WHITE;

        this.blackMaterialLabel = blackMaterialLabel;
        this.whiteMaterialLabel = whiteMaterialLabel;

        this.stats = stats;

        this.blackTimer = blackTimer;
        this.whiteTimer = whiteTimer;

        this.board = board;
        this.boardView = boardView;

        // the sound when a piece moves
        moveSound = new Sound("sound/chesspiecemove.wav");

        // the sound when a piece moves and puts the enemy king in check
        checkSound = new Sound("sound/chesspiecemove2.wav");

        Tile[][] tiles = board.getTiles();

        for(int i=0;i<8;i++) {
            for(int j=0;j<8;j++) {
                Tile t = tiles[i][j];

                t.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {   // clicking on a tile
                        super.mousePressed(e);

                        if(!started || gameIsOver) {   // if the start button wasn't pressed yet
                            return;           // or the already ended, then we don't alllow any moves
                        }

                        int tRow = t.getRow();
                        int tCol = t.getCol();

                        if(chosenPiece != null) {
                            if(chosenPiece.isValidMove(tRow,tCol,board)) {  // we check if we can
                                if(!chosenPiece.hasMoved()) {       // if its the first move of the
                                    chosenPiece.setMoved(true);    // currently chosen piece, we set
                                }                                 // the moved variable to true


                                if(tiles[tRow][tCol].hasPiece()) {   // if it has a piece then
                                    ChessPiece piece = tiles[tRow][tCol].getChessPiece();  // we remove it
                                    changeMaterial(piece);    // and update the material and the board
                                    board.getPieces(piece.getColor()).remove(piece);
                                    tiles[tRow][tCol].removeChessPiece();
                                }

                                int pRow = chosenPiece.getRow();
                                int pCol = chosenPiece.getCol();

                                tiles[pRow][pCol].removeChessPiece();

                                chosenPiece.setRow(tRow);
                                chosenPiece.setCol(tCol);
                                t.addChessPiece(chosenPiece);

                                chosenPiece = null;

                                nextTurn();

                                if(!MoveValidator.canMove(currentTurn,board)) {  // checking if the
                                    win(whosNext(),true); // other color can still move
                                }                                   // if it can't then the game is is over
                                else if(board.getKing(currentTurn).inCheck(board)) {
                                    checkSound.play();
                                }
                                else {
                                    moveSound.play();
                                }
                            }
                        }
                    }
                });

                ChessPiece p = t.getChessPiece();

                if(p == null) {   // if the current tile doesn't have a chess piece we skip
                    continue;
                }

                p.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        super.mousePressed(e);

                        int rowIdx = p.getRow();
                        int colIdx = p.getCol();


                        if(!started || gameIsOver) {
                            return;
                        }

                        if(p.getColor() == currentTurn) {  // if the color of the piece we clicked on
                            if(chosenPiece != null) {   // has the same color as the side that has to move
                                if(chosenPiece.type() == ChessPieceType.ROOK  // if we already chose a piece
                                        && p.type() == ChessPieceType.KING) {  // and the previously chosen
                                    Rook rook = (Rook)chosenPiece;   // piece and newly chosen piece
                                    King king = (King)p;            // is a king and a rook, then
                                                                    // we try to castle
                                    if(MoveValidator.isValidCastle(king,rook,board)) {
                                        castle(king,rook,board);
                                        chosenPiece = null;
                                    }
                                }
                                else if(chosenPiece.type() == ChessPieceType.KING
                                        && p.type() == ChessPieceType.ROOK) {
                                    Rook rook = (Rook)p;
                                    King king = (King)chosenPiece;

                                    if(MoveValidator.isValidCastle(king,rook,board)) {
                                        castle(king,rook,board);
                                        chosenPiece = null;
                                    }
                                }
                                else {      // otherwise we just change the previously chosen piece
                                    chosenPiece = p;
                                }
                            }
                            else { // if there was no previously chosen piece we just set the chosen piece
                                chosenPiece = p;
                            }
                        }
                        else if(chosenPiece != null) {  // else if we clicked on a piece that has the
                            if(chosenPiece.isValidMove(rowIdx,colIdx,board)) { // opposite color
                                if(!chosenPiece.hasMoved()) {              // of the side that has to move
                                    chosenPiece.setMoved(true);         // then if we can, we take down the piece
                                }

                                if(tiles[rowIdx][colIdx].hasPiece()) {
                                    ChessPiece piece = tiles[rowIdx][colIdx].getChessPiece();
                                    changeMaterial(piece);
                                    board.getPieces(piece.getColor()).remove(piece);
                                    tiles[rowIdx][colIdx].removeChessPiece();
                                }

                                int pRow = chosenPiece.getRow();
                                int pCol = chosenPiece.getCol();

                                tiles[pRow][pCol].removeChessPiece();

                                chosenPiece.setRow(rowIdx);
                                chosenPiece.setCol(colIdx);

                                tiles[rowIdx][colIdx].addChessPiece(chosenPiece);

                                chosenPiece = null;

                                nextTurn();

                                if(!MoveValidator.canMove(currentTurn,board)) {
                                    win(whosNext(),true);
                                }
                                else if(board.getKing(currentTurn).inCheck(board)) {
                                    checkSound.play();
                                }
                                else {
                                    moveSound.play();
                                }
                            }
                        }
                    }
                });

            }
        }
    }

    public void start() {
        this.started = true;
    }

    public ChessPieceColor whosNext() {
        if(this.currentTurn == ChessPieceColor.WHITE) {
            return ChessPieceColor.BLACK;
        }

        return ChessPieceColor.WHITE;
    }

    public ChessPieceColor oppositeColor(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return ChessPieceColor.BLACK;
        }

        return ChessPieceColor.WHITE;
    }

    public void nextTurn() {
        if(this.currentTurn == ChessPieceColor.WHITE) {
            this.currentTurn = ChessPieceColor.BLACK;
            whiteTimer.setPaused(true);
            blackTimer.setPaused(false);
        }
        else {
            this.currentTurn = ChessPieceColor.WHITE;
            whiteTimer.setPaused(false);
            blackTimer.setPaused(true);
        }

        numberOfMoves++;
    }

    public void castle(King king,Rook rook,Board board) {
        int kCol = king.getCol();

        int rRow = rook.getRow();
        int rCol = rook.getCol();

        int kNewCol = kCol;
        int rNewCol = rCol;

        if (kCol < rCol) {    // checking if its the rook thats right to the king or the rook
            kNewCol += 2;     // thats left to the king
            rNewCol -= 2;
        } else {
            kNewCol -= 2;
            rNewCol += 3;
        }

        Tile[][] tiles = board.getTiles();

        tiles[rRow][kCol].removeChessPiece();

        tiles[rRow][rCol].removeChessPiece();

        tiles[rRow][kNewCol].addChessPiece(king);
        tiles[rRow][rNewCol].addChessPiece(rook);

        king.setCol(kNewCol);
        rook.setCol(rNewCol);

        king.setMoved(true);
        rook.setMoved(true);

        moveSound.play();

        nextTurn();
    }

    public ChessTimer getTimer(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return whiteTimer;
        }
        return blackTimer;
    }

    public JLabel getMaterialLabel(ChessPieceColor color) {
        if(color == ChessPieceColor.WHITE) {
            return whiteMaterialLabel;
        }
        return blackMaterialLabel;
    }

    public int getMaterial(ChessPieceColor color) {
        if(color == ChessPieceColor.BLACK) {
            return blackMaterial;
        }
        return whiteMaterial;
    }

    public void setMaterial(ChessPieceColor color,int material) {
        if(color == ChessPieceColor.BLACK) {
            blackMaterial = material;
        }
        else {
            whiteMaterial = material;
        }
    }

    public void changeMaterial(ChessPiece piece) {
        int material = piece.getValue();

        if(piece.getColor() == ChessPieceColor.BLACK) {
            whiteMaterial += material;
            blackMaterial -= material;

            whiteMaterialLabel.setText("White Material: " + whiteMaterial);
            blackMaterialLabel.setText("Black Material: " + blackMaterial);
        }
        else {
            blackMaterial += material;
            whiteMaterial -= material;

            whiteMaterialLabel.setText("White Material: " + whiteMaterial);
            blackMaterialLabel.setText("Black Material: " + blackMaterial);
        }
    }

    public void win(ChessPieceColor color,boolean byCheckmate) {
        Sound sound = new Sound("sound/win-sound.wav");
        sound.play();

        gameIsOver = true;

        whiteTimer.setStopped(true);
        blackTimer.setStopped(true);

        JLabel label = getMaterialLabel(color);
        label.setText("WINNER");

        label = getMaterialLabel(oppositeColor(color));
        label.setText("LOSER");

        String colorString = color == ChessPieceColor.WHITE ? "WHITE" : "BLACK";

        stats.setWins(color,stats.getWins(color)+1);

        if(byCheckmate) {
            stats.setCheckmates(color,stats.getCheckmates(color) + 1);
            boardView.showMsg(colorString + " WINS BY CHECKMATE");
        }
        else {
            boardView.showMsg(colorString + " WINS");
        }

        stats.updateStatsFile();
    }

    public void draw() {
        gameIsOver = true;

        whiteTimer.setStopped(true);
        blackTimer.setStopped(true);

        stats.setTies(stats.getTies()+1);
        stats.updateStatsFile();

        boardView.showMsg("DRAW");
    }

    public void timeIsUp(ChessPieceColor color) {
        ChessTimer timer;

        if(color == ChessPieceColor.WHITE) {
            timer = whiteTimer;
        }
        else {
            timer = blackTimer;
        }

        if(timer.getCurrentMinute() + timer.getCurrentSecond() == 0) { // time is up
            List<ChessPiece> pieces = board.getPieces(oppositeColor(color));

            // checking if the opposite color, who's time didn't run out yet,
            // has only a king or only a king and a (knight or bishop) then it's a draw
            // since he can't checkmate with those pieces
            if(pieces.size() == 1 || (pieces.size() == 2 && !pieces.stream().filter(
                    p -> p.type() == ChessPieceType.KNIGHT
                            || p.type() == ChessPieceType.BISHOP).toList().isEmpty())) {

                draw();
            }
            else {
                win(oppositeColor(color),false);
            }
        }
    }
}
