package guicomponents;

import javax.swing.*;
import java.awt.*;

public class BackgroundPanel extends JPanel {   // panel that has a background image
    private Image img;

    public BackgroundPanel() {
        this.img = null;
    }

    public BackgroundPanel(Image img) {
        this.img = img;
        this.setLayout(new BorderLayout());
    }

    public void setImage(Image img) {
        this.img = img;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(img,0,0,this.getWidth()+200,this.getHeight()+200,this);
    }
}
