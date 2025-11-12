package imageExample.views;

import java.io.File;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.image.BufferedImage;
import java.io.IOException;


public class CardsDisplay {
    public CardsDisplay() {
        JFrame frame = new JFrame();
        JPanel panel = new JPanel(new GridLayout(1, 1));
        String imageDir = "src/main/resources/";
        String cardImagePath = imageDir + "uno.png";

        File file = new File(cardImagePath);
        BufferedImage img; 
        
        try {
            img = ImageIO.read(file);
            ImageIcon icon = new ImageIcon(img);
            JLabel label = new JLabel(icon);
            panel.add(label);
            frame.add(panel);
            frame.pack();
            frame.setVisible(true);
        } catch (IOException e) {
            System.out.println(cardImagePath + " not found");
        }

        // Add each image to the grid as a JLabel

    }
    
}
