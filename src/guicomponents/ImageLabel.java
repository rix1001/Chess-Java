package guicomponents;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class ImageLabel extends JLabel {   // label that has an iamge
    private BufferedImage img;

    public ImageLabel() {
        this.img = null;
        this.setHorizontalAlignment(CENTER);
        this.setVerticalAlignment(CENTER);
    }

    public ImageLabel(BufferedImage img) {
        this.img = img;
        this.setHorizontalAlignment(CENTER);
        this.setVerticalAlignment(CENTER);
    }

    public void setImage(BufferedImage img) {
        this.img = img;
    }

    @Override
    public void paintComponent(Graphics g) {
        int w = getWidth();
        int h = getHeight();

        g.drawImage(img,0,0,w-10,h-15,this);

        super.paintComponent(g);
    }
}
