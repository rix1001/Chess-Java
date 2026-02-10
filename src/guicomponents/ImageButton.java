package guicomponents;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;

public class ImageButton extends JButton {   // button that has an image
    private BufferedImage img;

    public ImageButton(String text,BufferedImage img) {
        super(text);

        setContentAreaFilled(false);
        setFocusPainted(false);


        this.img = img;
    }

    @Override
    public void paintComponent(Graphics g) {
        int w = getWidth();
        int h = getHeight();

        g.drawImage(img,0,0,w,h,this);

        super.paintComponent(g);  // calling it at end of function so the image doesnt overlay the text
    }
}
