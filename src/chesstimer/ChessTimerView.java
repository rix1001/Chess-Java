package chesstimer;

import javax.swing.*;
import java.awt.*;

public class ChessTimerView extends JPanel {
    private final ChessTimer timer;

    public ChessTimerView(ChessTimer timer) {
        this.timer = timer;
        this.setOpaque(false);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setFont(new Font("Algerian",Font.PLAIN,28));
        g.setColor(Color.WHITE);

        String minute =  Integer.toString(timer.getCurrentMinute());

        if(minute.length() == 1) {   // we always make the numbers two digits
            minute = "0".concat(minute);
        }

        String second = Integer.toString(timer.getCurrentSecond());

        if(second.length() == 1) {
            second = "0".concat(second);
        }

        g.drawString(minute + ":" + second,15,this.getHeight() / 2);
    }
}
