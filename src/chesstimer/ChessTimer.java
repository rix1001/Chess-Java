package chesstimer;

import board.BoardControl;
import chesscomponents.chesspiece.ChessPieceColor;

public class ChessTimer {
    private int currentMinute,currentSecond;
    private boolean paused,stopped;
    private BoardControl boardControl;
    private ChessPieceColor color;

    public ChessTimer(int startMinute,int startSecond) {
        this.currentMinute = startMinute;       // we don't need a startMinute and startSecond variable
        this.currentSecond = startSecond;       // since the timer can be paused, we always continue
                                                // from the current minute and second
        this.paused = false;
        this.stopped = false;

        this.boardControl = null;
        this.color = null;
    }

    public int getCurrentMinute() {
        return currentMinute;
    }

    public int getCurrentSecond() {
        return currentSecond;
    }

    public void setCurrentMinute(int currentMinute) {
        this.currentMinute = currentMinute;
    }

    public void setCurrentSecond(int currentSecond) {
        this.currentSecond = currentSecond;
    }

    public boolean isPaused() {
        return paused;
    }

    public void setPaused(boolean value) {
        paused = value;
    }

    public boolean isStopped() {
        return stopped;
    }

    public void setStopped(boolean value) {
        stopped = value;
    }

    public int totalSeconds() {
        return currentMinute * 60 + currentSecond;
    }

    public BoardControl getBoardControl() {
        return boardControl;
    }

    public void setBoardControl(BoardControl boardControl) {
        this.boardControl = boardControl;
    }

    public ChessPieceColor getColor() {
        return color;
    }

    public void setColor(ChessPieceColor color) {
        this.color = color;
    }
}
