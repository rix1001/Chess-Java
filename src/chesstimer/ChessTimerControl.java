package chesstimer;

import board.BoardControl;
import chesscomponents.chesspiece.ChessPieceColor;

public class ChessTimerControl implements Runnable {
    private final ChessTimer timer;
    private final ChessTimerView timerView;

    public ChessTimerControl(ChessTimer timer, ChessTimerView timerView) {
        this.timer = timer;
        this.timerView = timerView;
    }

    @Override
    public void run() {
        int currentMinute = timer.getCurrentMinute();
        int currentSecond = timer.getCurrentSecond();

        while(timer.totalSeconds() > 0 && !timer.isStopped()) {
            while(timer.isPaused() && !timer.isStopped()) {
                try {
                    Thread.sleep(1);    // sleeping till it's paused
                }
                catch(InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

            timerView.repaint();

            if(currentSecond > 0) {
                currentSecond--;
                timer.setCurrentSecond(currentSecond);
            }
            else {
                currentMinute--;
                currentSecond = 59;
                timer.setCurrentMinute(currentMinute);
                timer.setCurrentSecond(currentSecond);
            }

            try {
                Thread.sleep(1000);
            }
            catch(InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


        if(timer.totalSeconds() > 0) {   // the timer was forced to stop, the time didn't run out
            return;
        }

        BoardControl boardControl = timer.getBoardControl();
        ChessPieceColor color = timer.getColor();


        if(boardControl != null && color != null) {   // if we exited the loop then the time ran out
            boardControl.timeIsUp(color);
        }
    }
}
